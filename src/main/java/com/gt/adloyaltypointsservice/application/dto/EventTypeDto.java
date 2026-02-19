package com.gt.adloyaltypointsservice.application.dto;

import com.gt.adloyaltypointsservice.persistence.entities.EventTypeEntity;

public record EventTypeDto(Long eventTypeId, Long sourceProductId, String eventName) {

    public static EventTypeDto mapFromEntity(EventTypeEntity eventTypeEntity) {
        return new EventTypeDto(
                eventTypeEntity.getEventTypeId(),
                eventTypeEntity.getSourceProductId(),
                eventTypeEntity.getEventName()
        );
    }
}