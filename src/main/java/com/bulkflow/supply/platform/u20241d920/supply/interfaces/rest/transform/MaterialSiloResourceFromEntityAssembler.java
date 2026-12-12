package com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.resources.MaterialQuantityResource;
import com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.resources.MaterialSiloResource;

public class MaterialSiloResourceFromEntityAssembler {
    private MaterialSiloResourceFromEntityAssembler() {}

    public static MaterialSiloResource toResourceFromEntity(MaterialSilo e) {
        return new MaterialSiloResource(e.getId(), e.getSiloCode(), e.getLocationCode(),
                new MaterialQuantityResource(e.getAvailableQuantity().amount(), e.getAvailableQuantity().unit()),
                e.getActiveOrderId(), e.getSiloStatus().name());
    }
}
