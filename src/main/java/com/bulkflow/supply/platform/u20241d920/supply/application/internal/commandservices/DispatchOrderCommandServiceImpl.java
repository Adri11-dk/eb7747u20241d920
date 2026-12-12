package com.bulkflow.supply.platform.u20241d920.supply.application.internal.commandservices;


import com.bulkflow.supply.platform.u20241d920.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u20241d920.shared.application.result.Result;
import com.bulkflow.supply.platform.u20241d920.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241d920.shared.infrastructure.events.DomainEventPublisher;
import com.bulkflow.supply.platform.u20241d920.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u20241d920.supply.application.commandservices.DispatchOrderCommandService;
import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u20241d920.supply.domain.repositories.DispatchOrderRepository;
import com.bulkflow.supply.platform.u20241d920.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

@Service
@RequiredArgsConstructor
public class DispatchOrderCommandServiceImpl implements DispatchOrderCommandService {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss").withResolverStyle(ResolverStyle.STRICT);
    private static final ZoneId LIMA = ZoneId.of("America/Lima");

    private final MaterialSiloRepository siloRepository;
    private final DispatchOrderRepository orderRepository;
    private final DomainEventPublisher eventPublisher;

    @Override
    @Transactional
    public Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand cmd) {
        if (cmd.siloId() == null || cmd.siloId() <= 0)
            return fail(ApplicationError.badRequest("error.invalid-silo-id", "Silo ID must be a positive number."));
        if (cmd.productionLineCode() == null || !cmd.productionLineCode().matches("^[A-Z]{3}\\d{3}$"))
            return fail(ApplicationError.badRequest("error.invalid-production-line-code", "Invalid production line code."));

        MaterialQuantity quantity;
        try {
            quantity = new MaterialQuantity(cmd.amount(), cmd.unit());
            if (!quantity.isPositive()) return fail(ApplicationError.badRequest("error.invalid-quantity", "Requested quantity must be positive."));
        } catch (IllegalArgumentException ex) {
            return fail(ApplicationError.badRequest("error.invalid-quantity", "Invalid requested quantity."));
        }

        LocalDateTime requestedAt;
        try {
            if (cmd.requestedAt() == null) throw new DateTimeParseException("", "", 0);
            requestedAt = LocalDateTime.parse(cmd.requestedAt(), FORMATTER);
        } catch (DateTimeParseException ex) {
            return fail(ApplicationError.badRequest("error.invalid-requested-at", "Invalid requested date."));
        }
        if (requestedAt.isAfter(LocalDateTime.now(LIMA)))
            return fail(ApplicationError.badRequest("error.invalid-requested-at", "Requested date cannot be in the future."));

        var siloOpt = siloRepository.findById(cmd.siloId());
        if (siloOpt.isEmpty())
            return fail(ApplicationError.notFound("error.silo-not-found", "Material silo not found."));
        var silo = siloOpt.get();

        if (!silo.isEligibleForDispatch())
            return fail(ApplicationError.conflict("error.silo-unavailable", "Material silo is unavailable."));
        if (!silo.getAvailableQuantity().unit().equals(quantity.unit()))
            return fail(ApplicationError.unprocessable("error.unit-mismatch", "Requested quantity unit does not match material silo unit."));
        if (quantity.amount().compareTo(silo.getAvailableQuantity().amount()) > 0)
            return fail(ApplicationError.unprocessable("error.insufficient-quantity", "Insufficient available material quantity."));

        var saved = orderRepository.save(new DispatchOrder(cmd.siloId(), cmd.productionLineCode(), quantity, requestedAt));
        saved.registerCreatedEvent();
        eventPublisher.publishAndClearEvents(saved);
        return Result.success(saved);
    }

    private Result<DispatchOrder, ApplicationError> fail(ApplicationError error) {
        if (TransactionSynchronizationManager.isActualTransactionActive())
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        return Result.failure(error);
    }
}
