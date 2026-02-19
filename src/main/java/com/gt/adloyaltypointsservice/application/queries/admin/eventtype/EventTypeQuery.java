package com.gt.adloyaltypointsservice.application.queries.admin.eventtype;

import com.gt.adloyaltypointsservice.application.dto.EventTypeDto;
import com.gt.adloyaltypointsservice.channels.web.request.CreateEventTypeRequest;

import java.util.List;

public interface EventTypeQuery {
    List<EventTypeDto> getAllEventTypes();

    List<EventTypeDto> getEventTypesByProductId(long productId);

    EventTypeDto getEventTypeBytId(long id);
}
