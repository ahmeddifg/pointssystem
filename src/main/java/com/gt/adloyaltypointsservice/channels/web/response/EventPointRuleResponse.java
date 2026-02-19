package com.gt.adloyaltypointsservice.channels.web.response;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;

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
    public static EventPointRuleResponse fromModel(EventPointRuleDto dto) {
        return new EventPointRuleResponse(
                dto.ruleId(),
                dto.sourceProductId(),
                dto.eventSizeId(),
                dto.eventTypeId(),
                dto.earnPoints(),
                dto.burnPoints(),
                dto.ruleActive(),
                dto.pointsExpirationDays(),
                dto.createdBy()
        );
    }
}
