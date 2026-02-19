package com.gt.adloyaltypointsservice.shared;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiError(
        String errorCode,
        String message,
        String correlationId,
        Instant timestamp,
        Map<String, Object> details
) {

    public ApiError(String errorCode, String message, String correlationId) {
        this(errorCode, message, correlationId, Instant.now(), null);
    }

    public ApiError(String errorCode, String message, String correlationId, Map<String, Object> details) {
        this(errorCode, message, correlationId, Instant.now(), details);
    }
}
