package com.gt.adloyaltypointsservice.application.queries.eventsize;

import com.gt.adloyaltypointsservice.domain.model.EventSize;

import java.util.List;

public interface EventSizeQuery {

    List<EventSize> getAllEventSizes();
    EventSize getEventSize(long id);
}
