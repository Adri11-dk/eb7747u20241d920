package com.bulkflow.supply.platform.u20241d920.shared.interfaces.rest.transform;

import com.bulkflow.supply.platform.u20241d920.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u20241d920.shared.application.result.Result;
import com.bulkflow.supply.platform.u20241d920.shared.interfaces.rest.resources.ErrorResource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.function.Function;

public class ResponseEntityAssembler {
    private ResponseEntityAssembler() {}

    public static <T, R> ResponseEntity<?> toResponse(Result<T, ApplicationError> result, Function<T, R> mapper, HttpStatusCode status) {
        return switch (result) {
            case Result.Success<T, ApplicationError> s -> ResponseEntity.status(status).body(mapper.apply(s.value()));
            case Result.Failure<T, ApplicationError> f -> toErrorResponse(f.error());
        };
    }

    public static ResponseEntity<ErrorResource> toErrorResponse(ApplicationError error) {
        String msg = error.defaultMessage();
        try {
            var bundle = ResourceBundle.getBundle("messages", LocaleContextHolder.getLocale());
            if (bundle.containsKey(error.messageKey())) msg = bundle.getString(error.messageKey());
        } catch (MissingResourceException ignored) {}
        return ResponseEntity.status(error.status()).body(new ErrorResource(error.status(), msg));
    }
}
