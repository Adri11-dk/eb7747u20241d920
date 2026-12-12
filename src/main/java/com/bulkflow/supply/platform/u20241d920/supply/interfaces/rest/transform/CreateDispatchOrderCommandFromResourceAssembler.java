package com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u20241d920.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.resources.CreateDispatchOrderResource;

public class CreateDispatchOrderCommandFromResourceAssembler {
    private CreateDispatchOrderCommandFromResourceAssembler() {}

    public static CreateDispatchOrderCommand toCommandFromResource(CreateDispatchOrderResource r) {
        return new CreateDispatchOrderCommand(r.siloId(), r.productionLineCode(),
                r.requestedQuantity() != null ? r.requestedQuantity().amount() : null,
                r.requestedQuantity() != null ? r.requestedQuantity().unit() : null,
                r.requestedAt());
    }
}
