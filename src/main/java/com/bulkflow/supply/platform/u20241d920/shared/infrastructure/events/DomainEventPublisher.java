package com.bulkflow.supply.platform.u20241d920.shared.infrastructure.events;

import com.bulkflow.supply.platform.u20241d920.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DomainEventPublisher {
    private final ApplicationEventPublisher publisher;

    public <T extends AbstractDomainAggregateRoot<T>> void publishAndClearEvents(T aggregate) {
        if (aggregate == null) return;
        aggregate.domainEvents().forEach(publisher::publishEvent);
        aggregate.clearDomainEvents();
    }
}
