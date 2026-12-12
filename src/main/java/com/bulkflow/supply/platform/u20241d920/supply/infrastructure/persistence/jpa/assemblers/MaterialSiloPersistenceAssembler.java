package com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.assemblers;


import com.bulkflow.supply.platform.u20241d920.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.entities.MaterialSiloPersistenceEntity;

public class MaterialSiloPersistenceAssembler {
    private MaterialSiloPersistenceAssembler() {}

    public static MaterialSilo toDomain(MaterialSiloPersistenceEntity e) {
        return new MaterialSilo(e.getId(), e.getSiloCode(), e.getLocationCode(),
                new MaterialQuantity(e.getAvailableQuantityAmount(), e.getAvailableQuantityUnit()),
                e.getActiveOrderId(), e.getVersion());
    }

    public static MaterialSiloPersistenceEntity toPersistence(MaterialSilo d) {
        var e = new MaterialSiloPersistenceEntity();
        e.setId(d.getId());
        e.setSiloCode(d.getSiloCode());
        e.setLocationCode(d.getLocationCode());
        e.setAvailableQuantityAmount(d.getAvailableQuantity().amount());
        e.setAvailableQuantityUnit(d.getAvailableQuantity().unit());
        e.setActiveOrderId(d.getActiveOrderId());
        e.setVersion(d.getVersion());
        return e;
    }
}
