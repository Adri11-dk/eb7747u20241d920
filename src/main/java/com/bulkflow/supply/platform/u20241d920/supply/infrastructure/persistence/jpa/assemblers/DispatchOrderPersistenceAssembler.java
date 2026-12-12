package com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.assemblers;


import com.bulkflow.supply.platform.u20241d920.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.entities.DispatchOrderPersistenceEntity;

public class DispatchOrderPersistenceAssembler {
    private DispatchOrderPersistenceAssembler() {}

    public static DispatchOrder toDomain(DispatchOrderPersistenceEntity e) {
        return new DispatchOrder(e.getId(), e.getSiloId(), e.getProductionLineCode(),
                new MaterialQuantity(e.getRequestedQuantityAmount(), e.getRequestedQuantityUnit()),
                e.getDispatchStatus(), e.getRequestedAt());
    }

    public static DispatchOrderPersistenceEntity toPersistence(DispatchOrder d) {
        var e = new DispatchOrderPersistenceEntity();
        e.setId(d.getId());
        e.setSiloId(d.getSiloId());
        e.setProductionLineCode(d.getProductionLineCode());
        e.setRequestedQuantityAmount(d.getRequestedQuantity().amount());
        e.setRequestedQuantityUnit(d.getRequestedQuantity().unit());
        e.setDispatchStatus(d.getDispatchStatus());
        e.setRequestedAt(d.getRequestedAt());
        return e;
    }
}
