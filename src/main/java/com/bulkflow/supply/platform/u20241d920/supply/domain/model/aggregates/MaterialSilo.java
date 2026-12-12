package com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u20241d920.supply.domain.model.valueobjects.SiloStatus;
import com.bulkflow.supply.platform.u20241d920.shared.domain.model.valueobjects.MaterialQuantity;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MaterialSilo {
    private Long id;
    private String siloCode;
    private String locationCode;
    private MaterialQuantity availableQuantity;
    private Long activeOrderId;
    private Long version;

    public MaterialSilo(String siloCode, String locationCode, MaterialQuantity availableQuantity) {
        if (siloCode == null || !siloCode.matches("^BF-\\d{6}$")) throw new IllegalArgumentException("Invalid silo code.");
        if (locationCode == null || locationCode.isBlank()) throw new IllegalArgumentException("Location code is required.");
        if (availableQuantity == null) throw new IllegalArgumentException("Available quantity is required.");
        this.siloCode = siloCode;
        this.locationCode = locationCode;
        this.availableQuantity = availableQuantity;
    }

    public SiloStatus getSiloStatus() {
        return availableQuantity.isPositive() && activeOrderId == null ? SiloStatus.AVAILABLE : SiloStatus.UNAVAILABLE;
    }

    public boolean isEligibleForDispatch() {
        return getSiloStatus() == SiloStatus.AVAILABLE;
    }

    public void dispatch(MaterialQuantity requestedQuantity, Long orderId) {
        if (!isEligibleForDispatch()) throw new IllegalStateException("Material silo is unavailable.");
        this.availableQuantity = this.availableQuantity.subtract(requestedQuantity);
        this.activeOrderId = orderId;
    }
}
