package com.gt.adloyaltypointsservice.application.dto.commanddto;

public record CreateEventPointRuleCommandDto(
        Long sourceProductId,
        Long eventTypeId,
        Long eventSizeId,
        Integer earnPoints,
        Integer burnPoints,
        boolean ruleActive,
        Integer pointsExpirationDays,
        String createdBy
) {
}
