package com.gt.adloyaltypointsservice.channels.web.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record UpdateSourceProductRequest(
        @NotNull(message = "userBusinessId is required")
        @Positive(message = "userBusinessId must be positive")
        Long userBusinessId
) {
}
