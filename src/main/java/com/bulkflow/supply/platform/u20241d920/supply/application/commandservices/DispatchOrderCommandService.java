package com.bulkflow.supply.platform.u20241d920.supply.application.commandservices;

import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u20241d920.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u20241d920.shared.application.result.Result;
import com.bulkflow.supply.platform.u20241d920.supply.application.commands.CreateDispatchOrderCommand;

public interface DispatchOrderCommandService {
    Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command);
}
