package com.gt.adloyaltypointsservice.application.dto.commanddto;

public record UpdateEventPointRuleCommandDto(
        Integer earnPoints,
        Integer burnPoints,
        Boolean ruleActive,
        Integer pointsExpirationDays
) {
}
