package com.gt.adloyaltypointsservice.channels.web.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateEventTypeRequest(
        @NotNull(message = "sourceProductId is required")
        @Positive(message = "sourceProductId must be positive")
        Long sourceProductId,

        @NotBlank(message = "eventName is required")
        String eventName
) {
}
