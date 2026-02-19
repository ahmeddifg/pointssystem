package com.gt.adloyaltypointsservice.application.queries.eventsize;

import com.gt.adloyaltypointsservice.application.dto.EventSizeDto;

import java.util.List;

public interface EventSizeQuery {

    List<EventSizeDto> getAllEventSizes();
    EventSizeDto getEventSize(long id);
}
