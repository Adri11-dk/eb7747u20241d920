package com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u20241d920.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.bulkflow.supply.platform.u20241d920.supply.domain.model.events.DispatchOrderCreatedEvent;
import com.bulkflow.supply.platform.u20241d920.supply.domain.model.valueobjects.DispatchStatus;
import com.bulkflow.supply.platform.u20241d920.shared.domain.model.valueobjects.MaterialQuantity;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;

@Getter
@AllArgsConstructor
public class DispatchOrder extends AbstractDomainAggregateRoot<DispatchOrder> {
    private Long id;
    private Long siloId;
    private String productionLineCode;
    private MaterialQuantity requestedQuantity;
    private DispatchStatus dispatchStatus;
    private LocalDateTime requestedAt;

    public DispatchOrder(Long siloId, String productionLineCode, MaterialQuantity requestedQuantity, LocalDateTime requestedAt) {
        if (siloId == null || siloId <= 0) throw new IllegalArgumentException("Invalid silo ID.");
        if (productionLineCode == null || !productionLineCode.matches("^[A-Z]{3}\\d{3}$")) throw new IllegalArgumentException("Invalid production line code.");
        if (requestedQuantity == null || !requestedQuantity.isPositive()) throw new IllegalArgumentException("Invalid quantity.");
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now(ZoneId.of("America/Lima")))) throw new IllegalArgumentException("Invalid date.");
        this.siloId = siloId;
        this.productionLineCode = productionLineCode;
        this.requestedQuantity = requestedQuantity;
        this.dispatchStatus = DispatchStatus.PENDING;
        this.requestedAt = requestedAt;
    }

    public void registerCreatedEvent() {
        registerDomainEvent(new DispatchOrderCreatedEvent(siloId, id, requestedQuantity, requestedAt));
    }
}
