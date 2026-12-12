package com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.adapters;

import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20241d920.shared.infrastructure.events.DomainEventPublisher;
import com.bulkflow.supply.platform.u20241d920.supply.domain.repositories.MaterialSiloRepository;
import com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.assemblers.MaterialSiloPersistenceAssembler;
import com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.repositories.MaterialSiloPersistenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MaterialSiloRepositoryImpl implements MaterialSiloRepository {
    private final MaterialSiloPersistenceRepository jpaRepo;
    private final DomainEventPublisher eventPublisher;

    @Override
    public Optional<MaterialSilo> findById(Long id) {
        return jpaRepo.findById(id).map(MaterialSiloPersistenceAssembler::toDomain);
    }

    @Override
    public List<MaterialSilo> findAll() {
        return jpaRepo.findAll().stream().map(MaterialSiloPersistenceAssembler::toDomain).toList();
    }

    @Override
    public MaterialSilo save(MaterialSilo silo) {
        var entity = MaterialSiloPersistenceAssembler.toPersistence(silo);
        if (silo.getId() != null)
            jpaRepo.findById(silo.getId()).ifPresent(existing -> entity.setCreatedAt(existing.getCreatedAt()));
        var saved = jpaRepo.saveAndFlush(entity);
        eventPublisher.publishAndClearEvents(silo);
        return MaterialSiloPersistenceAssembler.toDomain(saved);
    }

    @Override
    public long count() {
        return jpaRepo.count();
    }
}
