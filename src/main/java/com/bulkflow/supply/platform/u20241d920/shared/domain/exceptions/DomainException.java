package com.bulkflow.supply.platform.u20241d920.shared.domain.exceptions;

import lombok.Getter;

@Getter
public class DomainException extends RuntimeException {
    private final ApplicationError error;

    public DomainException(ApplicationError error) {
        super(error.defaultMessage());
        this.error = error;
    }
}
