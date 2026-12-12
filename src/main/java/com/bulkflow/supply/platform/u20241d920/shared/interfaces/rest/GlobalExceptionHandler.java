package com.bulkflow.supply.platform.u20241d920.shared.interfaces.rest;

import com.bulkflow.supply.platform.u20241d920.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u20241d920.shared.domain.exceptions.DomainException;
import com.bulkflow.supply.platform.u20241d920.shared.interfaces.rest.resources.ErrorResource;
import com.bulkflow.supply.platform.u20241d920.shared.interfaces.rest.transform.ResponseEntityAssembler;
import jakarta.persistence.OptimisticLockException;
import org.springframework.dao.ConcurrencyFailureException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(DomainException.class)
    public ResponseEntity<ErrorResource> handleDomain(DomainException ex) {
        return ResponseEntityAssembler.toErrorResponse(ex.getError());
    }

    @ExceptionHandler({ObjectOptimisticLockingFailureException.class, OptimisticLockException.class, ConcurrencyFailureException.class})
    public ResponseEntity<ErrorResource> handleConflict(Exception ex) {
        return ResponseEntityAssembler.toErrorResponse(ApplicationError.conflict("error.concurrency-conflict", "Resource was updated concurrently. Please retry."));
    }

    @ExceptionHandler({MethodArgumentNotValidException.class, HttpMessageNotReadableException.class, IllegalArgumentException.class})
    public ResponseEntity<ErrorResource> handleBadRequest(Exception ex) {
        return ResponseEntityAssembler.toErrorResponse(ApplicationError.badRequest("error.validation", "Invalid request data."));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResource> handleUnexpected(Exception ex) {
        return ResponseEntityAssembler.toErrorResponse(new ApplicationError(500, "error.unexpected", "Unexpected internal error."));
    }
}
