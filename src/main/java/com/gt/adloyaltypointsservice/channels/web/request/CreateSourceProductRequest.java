package com.gt.adloyaltypointsservice.channels.web.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateSourceProductRequest(
        @NotNull(message = "sourceProductId is required")
        @Positive(message = "sourceProductId must be positive")
        Long sourceProductId,

        String  productName
) {
}
