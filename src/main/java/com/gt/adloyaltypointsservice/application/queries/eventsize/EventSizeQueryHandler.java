package com.gt.adloyaltypointsservice.application.queries.eventsize;

import com.gt.adloyaltypointsservice.domain.model.EventSize;
import com.gt.adloyaltypointsservice.persistence.mappers.EventSizeMapper;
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
    public List<EventSize> getAllEventSizes() {
        return this.eventSizeRepository.findAll().stream().
                map(ob -> new EventSize(ob.getEventSizeId(),ob.getEventSizeName())).toList();
    }

    @Override
    public EventSize getEventSize(long id) {
        return EventSizeMapper.entityToDomain(this.eventSizeRepository.findById(id).get());
    }
}
