package com.gt.adloyaltypointsservice.channels.web.response;

import com.gt.adloyaltypointsservice.domain.model.EventSize;

public record EventSizeResponse(long eventSizeId, String eventSizeName) {

    public static EventSizeResponse fromModel(EventSize eventSize){
        return new EventSizeResponse(eventSize.getEventSizeId(),eventSize.getEventSizeName());
    }
}
