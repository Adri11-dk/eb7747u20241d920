package com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.resources;

public record CreateDispatchOrderResource(Long siloId, String productionLineCode, MaterialQuantityResource requestedQuantity, String requestedAt) {
}
