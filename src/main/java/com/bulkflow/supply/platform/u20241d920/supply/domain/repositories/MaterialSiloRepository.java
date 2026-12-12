package com.bulkflow.supply.platform.u20241d920.supply.domain.repositories;

import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.MaterialSilo;

import java.util.List;
import java.util.Optional;

public interface MaterialSiloRepository {
    Optional<MaterialSilo> findById(Long id);
    List<MaterialSilo> findAll();
    MaterialSilo save(MaterialSilo materialSilo);
    long count();
}