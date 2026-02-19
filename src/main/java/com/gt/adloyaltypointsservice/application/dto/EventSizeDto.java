package com.gt.adloyaltypointsservice.application.dto;

import com.gt.adloyaltypointsservice.persistence.entities.EventSizeEntity;

public record EventSizeDto(Long eventSizeId, String eventSizeName) {

    public static EventSizeDto mapFromEntity(EventSizeEntity eventSizeEntity){
        return new EventSizeDto(eventSizeEntity.getEventSizeId(),eventSizeEntity.getEventSizeName());
    }
}
