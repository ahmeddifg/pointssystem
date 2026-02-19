package com.gt.adloyaltypointsservice.application.queries.admin.eventsize;

import com.gt.adloyaltypointsservice.application.dto.EventSizeDto;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import com.gt.adloyaltypointsservice.persistence.repositories.EventSizeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventSizeQueryHandler implements EventSizeQuery {

    private final EventSizeRepository eventSizeRepository;

    public EventSizeQueryHandler(EventSizeRepository eventSizeRepository){
        this.eventSizeRepository=eventSizeRepository;
    }


    @Override
    public List<EventSizeDto> getAllEventSizes() {
        return this.eventSizeRepository.findAll().stream().
                map(EventSizeDto::mapFromEntity).toList();
    }

    @Override
    public EventSizeDto getEventSize(long id) {
        return EventSizeDto.mapFromEntity(this.eventSizeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundError("EventSize", id)));
    }
}
