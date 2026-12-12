package com.bulkflow.supply.platform.u20241d920.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

public record MaterialQuantity(BigDecimal amount, String unit) {
    private static final BigDecimal MAX = new BigDecimal("9999999999999.99");

    public MaterialQuantity {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Amount must be non-negative.");
        if (amount.stripTrailingZeros().scale() > 2 || amount.compareTo(MAX) > 0)
            throw new IllegalArgumentException("Amount must fit DECIMAL(15,2).");
        if (unit == null || (!"KG".equals(unit) && !"TON".equals(unit)))
            throw new IllegalArgumentException("Unit must be KG or TON.");
    }

    public boolean isPositive() {
        return amount.compareTo(BigDecimal.ZERO) > 0;
    }

    public MaterialQuantity subtract(MaterialQuantity other) {
        if (other == null || !unit.equals(other.unit))
            throw new IllegalArgumentException("Units must match.");
        BigDecimal remaining = amount.subtract(other.amount);
        if (remaining.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Insufficient quantity.");
        return new MaterialQuantity(remaining, unit);
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof MaterialQuantity q && amount.compareTo(q.amount) == 0 && unit.equals(q.unit));
    }

    @Override
    public int hashCode() {
        BigDecimal norm = amount.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : amount.stripTrailingZeros();
        return Objects.hash(norm, unit);
    }
}
