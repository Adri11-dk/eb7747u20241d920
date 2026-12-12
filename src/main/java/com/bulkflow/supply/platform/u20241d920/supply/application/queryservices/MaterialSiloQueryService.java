package com.bulkflow.supply.platform.u20241d920.supply.application.queryservices;

import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20241d920.supply.application.queries.GetAllMaterialSilosQuery;

import java.util.List;

public interface MaterialSiloQueryService {
    List<MaterialSilo> handle(GetAllMaterialSilosQuery query);
}
