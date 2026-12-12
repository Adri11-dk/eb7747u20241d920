package com.bulkflow.supply.platform.u20241d920.shared.application.result;

public record ApplicationError(int status, String messageKey, String defaultMessage) {
    public static ApplicationError badRequest(String key, String msg) { return new ApplicationError(400, key, msg); }
    public static ApplicationError notFound(String key, String msg) { return new ApplicationError(404, key, msg); }
    public static ApplicationError conflict(String key, String msg) { return new ApplicationError(409, key, msg); }
    public static ApplicationError unprocessable(String key, String msg) { return new ApplicationError(422, key, msg); }
}
