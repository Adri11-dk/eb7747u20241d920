package com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.u20241d920.supply.domain.model.valueobjects.DispatchStatus;
import com.bulkflow.supply.platform.u20241d920.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "dispatch_orders")
@Getter
@Setter
@NoArgsConstructor
public class DispatchOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false)
    private Long siloId;

    @Column(nullable = false, length = 6)
    private String productionLineCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedQuantityAmount;

    @Column(nullable = false, length = 3)
    private String requestedQuantityUnit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private DispatchStatus dispatchStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
