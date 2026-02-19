package com.gt.adloyaltypointsservice.application.dto;

import com.gt.adloyaltypointsservice.persistence.entities.EventPointRuleEntity;

public record EventPointRuleDto(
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

    public static EventPointRuleDto mapFromEntity(EventPointRuleEntity eventPointRuleEntity) {
        return new EventPointRuleDto(
                eventPointRuleEntity.getRuleId(),
                eventPointRuleEntity.getSourceProductId(),
                eventPointRuleEntity.getEventSizeId(),
                eventPointRuleEntity.getEventTypeId(),
                eventPointRuleEntity.getEarnPoints(),
                eventPointRuleEntity.getBurnPoints(),
                eventPointRuleEntity.isRuleActive(),
                eventPointRuleEntity.getPointsExpirationDays(),
                eventPointRuleEntity.getCreatedBy()
        );
    }
}