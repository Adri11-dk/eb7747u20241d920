package com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.repositories;

import com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.entities.DispatchOrderPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DispatchOrderPersistenceRepository extends JpaRepository<DispatchOrderPersistenceEntity, Long> {
}
