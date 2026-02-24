package com.gt.adloyaltypointsservice.channels.web.response;

public record EventPointRuleResponse(
        Long ruleId,
        Long sourceProductId,
        Long eventSizeId,
        Long eventTypeId,
        int earnPoints,
        int burnPoints,
        boolean ruleActive,
        int pointsExpirationDays,
        String createdBy
) {
}
