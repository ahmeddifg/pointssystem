package com.gt.adloyaltypointsservice.channels.web.response;

import com.gt.adloyaltypointsservice.application.dto.EventTypeDto;

public record EventTypeResponse(Long eventTypeId, Long sourceProductId, String eventName) {

    public static EventTypeResponse fromModel(EventTypeDto dto) {
        return new EventTypeResponse(dto.eventTypeId(), dto.sourceProductId(), dto.eventName());
    }
}
