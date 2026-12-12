package com.bulkflow.supply.platform.u20241d920.supply.application.commands;

import java.math.BigDecimal;

public record CreateDispatchOrderCommand(Long siloId, String productionLineCode, BigDecimal amount, String unit, String requestedAt) {
}
