package com.bulkflow.supply.platform.u20241d920.supply.application.internal.eventhandlers;


import com.bulkflow.supply.platform.u20241d920.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u20241d920.shared.domain.exceptions.DomainException;
import com.bulkflow.supply.platform.u20241d920.supply.domain.model.events.DispatchOrderCreatedEvent;
import com.bulkflow.supply.platform.u20241d920.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class DispatchOrderCreatedEventHandler {
    private final MaterialSiloRepository siloRepository;

    @EventListener
    public void on(DispatchOrderCreatedEvent event) {
        var silo = siloRepository.findById(event.siloId())
                .orElseThrow(() -> new DomainException(ApplicationError.notFound("error.silo-not-found", "Material silo not found.")));

        if (Objects.equals(silo.getActiveOrderId(), event.orderId())) return;
        if (!silo.isEligibleForDispatch())
            throw new DomainException(ApplicationError.conflict("error.silo-unavailable", "Material silo is unavailable."));
        if (!silo.getAvailableQuantity().unit().equals(event.requestedQuantity().unit()))
            throw new DomainException(ApplicationError.unprocessable("error.unit-mismatch", "Requested quantity unit does not match material silo unit."));
        if (event.requestedQuantity().amount().compareTo(silo.getAvailableQuantity().amount()) > 0)
            throw new DomainException(ApplicationError.unprocessable("error.insufficient-quantity", "Insufficient available material quantity."));

        silo.dispatch(event.requestedQuantity(), event.orderId());
        siloRepository.save(silo);
    }
}
