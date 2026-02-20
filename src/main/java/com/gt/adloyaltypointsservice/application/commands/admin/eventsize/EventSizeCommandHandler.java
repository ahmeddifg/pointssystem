package com.gt.adloyaltypointsservice.application.commands.admin.eventsize;

import com.gt.adloyaltypointsservice.application.dto.EventSizeDto;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import com.gt.adloyaltypointsservice.channels.web.request.CreateEventSizeRequest;
import com.gt.adloyaltypointsservice.channels.web.request.UpdateEventSizeRequest;
import com.gt.adloyaltypointsservice.persistence.entities.EventSizeEntity;
import com.gt.adloyaltypointsservice.persistence.repositories.EventSizeRepository;
import org.springframework.stereotype.Service;

@Service
public class EventSizeCommandHandler implements EventSizeCommand {


    private final EventSizeRepository eventSizeRepository;

    public EventSizeCommandHandler(EventSizeRepository eventSizeRepository) {
        this.eventSizeRepository = eventSizeRepository;
    }

    @Override
    public EventSizeDto createEventSize(CreateEventSizeRequest eventSizeDto) {
        EventSizeEntity eventSizeEntity=new EventSizeEntity();
        eventSizeEntity.setEventSizeName(eventSizeDto.eventSizeName());
        return EventSizeDto.mapFromEntity(this.eventSizeRepository.save(eventSizeEntity));
    }

    @Override
    public EventSizeDto updateEventSize(UpdateEventSizeRequest eventSizeDto) {
        EventSizeEntity eventSizeEntity=this.eventSizeRepository.findById(eventSizeDto.eventSizeId()).
                orElseThrow(()->new ResourceNotFoundError("EventSize", eventSizeDto.eventSizeId()));
        eventSizeEntity.setEventSizeName(eventSizeDto.eventSizeName());
        return EventSizeDto.mapFromEntity(this.eventSizeRepository.save(eventSizeEntity));
    }
}
