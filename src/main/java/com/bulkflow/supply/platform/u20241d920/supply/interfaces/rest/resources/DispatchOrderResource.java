package com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.resources;

public record DispatchOrderResource(Long id, Long siloId, String productionLineCode, MaterialQuantityResource requestedQuantity, String requestedAt, String dispatchStatus) {
}
