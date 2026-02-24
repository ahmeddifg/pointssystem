package com.gt.adloyaltypointsservice.application.commands.admin.eventsize;

import com.gt.adloyaltypointsservice.application.dto.EventSizeDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateEventSizeCommandDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.UpdateEventSizeCommandDto;

public interface EventSizeCommand {
    EventSizeDto createEventSize(CreateEventSizeCommandDto command);
    EventSizeDto updateEventSize(UpdateEventSizeCommandDto command);
}
