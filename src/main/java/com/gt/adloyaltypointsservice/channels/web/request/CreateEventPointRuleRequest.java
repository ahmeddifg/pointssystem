package com.gt.adloyaltypointsservice.channels.web.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateEventPointRuleRequest(
        @NotNull(message = "sourceProductId is required")
        @Positive
        Long sourceProductId,

        @NotNull(message = "eventTypeId is required")
        @Positive
        Long eventTypeId,

        @NotNull(message = "eventSizeId is required")
        @Positive
        Long eventSizeId,

        @NotNull(message = "earnPoints is required")
        @Min(0)
        Integer earnPoints,

        @NotNull(message = "burnPoints is required")
        @Min(0)
        Integer burnPoints,

        boolean ruleActive,

        @NotNull(message = "pointsExpirationDays is required")
        @Min(0)
        Integer pointsExpirationDays,

        String createdBy
) {
}
