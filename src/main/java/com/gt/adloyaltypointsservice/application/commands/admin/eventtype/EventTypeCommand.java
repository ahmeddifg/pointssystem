package com.gt.adloyaltypointsservice.application.commands.admin.eventtype;

import com.gt.adloyaltypointsservice.application.dto.EventTypeDto;
import com.gt.adloyaltypointsservice.channels.web.request.CreateEventTypeRequest;

public interface EventTypeCommand {
    EventTypeDto createEventType(CreateEventTypeRequest createEventTypeRequest);

    EventTypeDto updateEventType(long id, CreateEventTypeRequest createEventTypeRequest);

    void deleteEventType(long id);
}
