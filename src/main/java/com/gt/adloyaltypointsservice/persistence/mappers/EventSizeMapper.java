package com.gt.adloyaltypointsservice.persistence.mappers;

import com.gt.adloyaltypointsservice.domain.model.EventSize;
import com.gt.adloyaltypointsservice.persistence.entities.EventSizeEntity;

public class EventSizeMapper {
    public static EventSize entityToDomain(EventSizeEntity eventSizeEntity){
        if(eventSizeEntity ==null)
            return null;
        return new EventSize(eventSizeEntity.getEventSizeId(),eventSizeEntity.getEventSizeName());
    }

    public static EventSizeEntity domainToEntity(EventSize eventSize){
        if(eventSize ==null)
            return null;
        EventSizeEntity eventSizeEntity = new EventSizeEntity();
        eventSizeEntity.setEventSizeId(eventSize.getEventSizeId());
        eventSizeEntity.setEventSizeName(eventSize.getEventSizeName());
        return eventSizeEntity;
    }
}
