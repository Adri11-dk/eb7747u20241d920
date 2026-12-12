package com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.adapters;

import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.DispatchOrder;

import com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.assemblers.DispatchOrderPersistenceAssembler;
import com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.repositories.DispatchOrderPersistenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class DispatchOrderRepositoryImpl {
    private final DispatchOrderPersistenceRepository jpaRepo;

    @Override
    public DispatchOrder save(DispatchOrder order) {
        var saved = jpaRepo.saveAndFlush(DispatchOrderPersistenceAssembler.toPersistence(order));
        return DispatchOrderPersistenceAssembler.toDomain(saved);
    }
}
