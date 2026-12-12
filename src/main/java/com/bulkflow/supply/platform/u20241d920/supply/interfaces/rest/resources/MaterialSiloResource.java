package com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.resources;

public record MaterialSiloResource(Long id, String siloCode, String locationCode, MaterialQuantityResource availableQuantity, Long activeOrderId, String siloStatus ) {
}
