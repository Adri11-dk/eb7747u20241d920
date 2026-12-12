package com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.resources.DispatchOrderResource;
import com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.resources.MaterialQuantityResource;

import java.time.format.DateTimeFormatter;

public class DispatchOrderResourceFromEntityAssembler {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private DispatchOrderResourceFromEntityAssembler() {}

    public static DispatchOrderResource toResourceFromEntity(DispatchOrder e) {
        return new DispatchOrderResource(e.getId(), e.getSiloId(), e.getProductionLineCode(),
                new MaterialQuantityResource(e.getRequestedQuantity().amount(), e.getRequestedQuantity().unit()),
                e.getRequestedAt().format(FORMATTER), e.getDispatchStatus().name());
    }
}
