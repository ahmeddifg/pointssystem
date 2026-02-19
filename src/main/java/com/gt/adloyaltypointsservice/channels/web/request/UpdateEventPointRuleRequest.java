package com.gt.adloyaltypointsservice.channels.web.request;

import jakarta.validation.constraints.Min;

public record UpdateEventPointRuleRequest(
        @Min(0)
        Integer earnPoints,

        @Min(0)
        Integer burnPoints,

        Boolean ruleActive,

        @Min(0)
        Integer pointsExpirationDays
) {
}
