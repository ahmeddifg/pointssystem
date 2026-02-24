package com.gt.adloyaltypointsservice.application.commands.admin.eventtype;

import com.gt.adloyaltypointsservice.application.dto.EventTypeDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateEventTypeCommandDto;

public interface EventTypeCommand {
    EventTypeDto createEventType(CreateEventTypeCommandDto command);

    EventTypeDto updateEventType(long id, CreateEventTypeCommandDto command);

    void deleteEventType(long id);
}
