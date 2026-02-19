package com.gt.adloyaltypointsservice.channels.web.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateUserProductMappingRequest(
        @NotNull(message = "internalUserId is required")
        @Positive(message = "internalUserId must be positive")
        Long internalUserId,
        @NotNull(message = "sourceProductId is required")
        @Positive(message = "sourceProductId must be positive")
        Long sourceProductId,
        @NotBlank(message = "userProductExternalId is required")
        String userProductExternalId
) {
}
