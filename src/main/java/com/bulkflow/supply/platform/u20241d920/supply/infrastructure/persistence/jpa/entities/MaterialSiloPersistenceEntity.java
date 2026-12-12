package com.bulkflow.supply.platform.u20241d920.supply.infrastructure.persistence.jpa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor
public class MaterialSiloPersistenceEntity {
    @Column(nullable = false, unique = true, length = 9)
    private String siloCode;

    @Column(nullable = false)
    private String locationCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal availableQuantityAmount;

    @Column(nullable = false, length = 3)
    private String availableQuantityUnit;

    private Long activeOrderId;

    @Version
    private Long version;
}
