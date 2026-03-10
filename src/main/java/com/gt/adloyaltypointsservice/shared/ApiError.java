package com.gt.adloyaltypointsservice.shared;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiError(
        String errorCode,
        String message,
        String traceId,
        Instant timestamp,
        Map<String, Object> details
) {

    public ApiError(String errorCode, String message, String traceId) {
        this(errorCode, message, traceId, Instant.now(), null);
    }
}
