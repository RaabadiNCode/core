package com.rnc.core.api;

import java.time.Instant;
import java.util.List;

/** Stable error codes are for clients; messages are for people. Never include secrets. */
public record ErrorResponse(
        boolean success,
        String service,
        Instant timestamp,
        int status,
        String message,
        String errorCode,
        String path,
        List<FieldError> fieldErrors
) {
    public ErrorResponse {
        if (success) {
            throw new IllegalArgumentException("Use ApiResponse for successes");
        }
        fieldErrors = fieldErrors == null ? List.of() : List.copyOf(fieldErrors);
    }

    public static ErrorResponse of(String service, int status, String message,
                                   String errorCode, String path) {
        return of(service, status, message, errorCode, path, List.of());
    }

    public static ErrorResponse of(String service, int status, String message,
                                   String errorCode, String path, List<FieldError> fieldErrors) {
        return new ErrorResponse(false, service, Instant.now(), status, message, errorCode, path, fieldErrors);
    }

    /** Deliberately excludes rejected values, which may contain credentials or personal data. */
    public record FieldError(String field, String message) {
    }
}
