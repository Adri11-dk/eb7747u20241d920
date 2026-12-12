package com.bulkflow.supply.platform.u20241d920.supply.application.internal.eventhandlers;

import com.bulkflow.supply.platform.u20241d920.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241d920.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20241d920.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationReadyEventHandler {
    private final MaterialSiloRepository siloRepository;

    @EventListener
    @Transactional
    public void on(ApplicationReadyEvent event) {
        if (siloRepository.count() > 0) return;
        List.of(
                new MaterialSilo("BF-530001", "PLT01", new MaterialQuantity(new BigDecimal("18000"), "KG")),
                new MaterialSilo("BF-530002", "PLT02", new MaterialQuantity(new BigDecimal("62.5"), "TON")),
                new MaterialSilo("BF-530003", "PLT03", new MaterialQuantity(BigDecimal.ZERO, "KG")),
                new MaterialSilo("BF-530004", "PLT04", new MaterialQuantity(new BigDecimal("8750.25"), "KG"))
        ).forEach(siloRepository::save);
    }
}
