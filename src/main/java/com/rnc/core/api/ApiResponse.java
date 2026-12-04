package com.rnc.core.api;

import java.time.Instant;

/** Successful response envelope. HTTP status remains the transport's responsibility. */
public record ApiResponse<T>(
        boolean success,
        String service,
        Instant timestamp,
        String message,
        T data
) {
    public ApiResponse {
        if (!success) {
            throw new IllegalArgumentException("Use ErrorResponse for failures");
        }
    }

    public static <T> ApiResponse<T> of(String service, String message, T data) {
        return new ApiResponse<>(true, service, Instant.now(), message, data);
    }
}
