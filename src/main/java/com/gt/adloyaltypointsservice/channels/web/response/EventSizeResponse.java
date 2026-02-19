package com.gt.adloyaltypointsservice.channels.web.response;

import com.gt.adloyaltypointsservice.application.dto.EventSizeDto;

public record EventSizeResponse(long eventSizeId, String eventSizeName) {

    public static EventSizeResponse fromModel(EventSizeDto eventSize){
        return new EventSizeResponse(eventSize.eventSizeId(),eventSize.eventSizeName());
    }
}
