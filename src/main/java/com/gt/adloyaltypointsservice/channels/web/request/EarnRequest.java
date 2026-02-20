package com.gt.adloyaltypointsservice.channels.web.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EarnRequest(
        @NotNull(message = "sourceProductId is required")
        @Positive(message = "sourceProductId must be positive")
        Long sourceProductId,

        @NotNull(message = "eventTypeId is required")
        @Positive(message = "eventTypeId must be positive")
        Long eventTypeId,

        @NotNull(message = "eventSizeId is required")
        @Positive(message = "eventSizeId must be positive")
        Long eventSizeId,

        @NotNull(message = "userBusinessId is required")
        String userBusinessId,

        @NotBlank(message = "productTrnRefId is required")
        String productTrnRefId,

        String correlationId
) {
}
