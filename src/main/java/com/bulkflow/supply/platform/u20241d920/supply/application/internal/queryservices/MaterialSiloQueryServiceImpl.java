package com.bulkflow.supply.platform.u20241d920.supply.application.internal.queryservices;

import com.bulkflow.supply.platform.u20241d920.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.u20241d920.supply.application.queryservices.MaterialSiloQueryService;
import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20241d920.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaterialSiloQueryServiceImpl implements MaterialSiloQueryService {
    private final MaterialSiloRepository siloRepository;

    @Override
    public List<MaterialSilo> handle(GetAllMaterialSilosQuery query) {
        return siloRepository.findAll();
    }
}
