package com.bulkflow.supply.platform.u20241d920.supply.domain.repositories;

import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.DispatchOrder;

public interface DispatchOrderRepository {
    DispatchOrder save(DispatchOrder order);
}
