package com.bulkflow.supply.platform.u20241d920.shared.domain.model.aggregates;

import org.springframework.data.domain.AbstractAggregateRoot;
import java.util.Collection;

public class AbstractDomainAggregateRoot {
    protected void registerDomainEvent(Object event) { super.registerEvent(event); }
    @Override public Collection<Object> domainEvents() { return super.domainEvents(); }
    @Override public void clearDomainEvents() { super.clearDomainEvents(); }
}
