package com.gt.adloyaltypointsservice.application.commands.eventsize;

import com.gt.adloyaltypointsservice.application.dto.EventSizeDto;
import com.gt.adloyaltypointsservice.channels.web.request.CreateEventSizeRequest;
import com.gt.adloyaltypointsservice.channels.web.request.UpdateEventSizeRequest;

public interface EventSizeCommand {
    EventSizeDto createEventSize(CreateEventSizeRequest eventSizeDto);
    EventSizeDto updateEventSize(UpdateEventSizeRequest eventSizeDto);
}
