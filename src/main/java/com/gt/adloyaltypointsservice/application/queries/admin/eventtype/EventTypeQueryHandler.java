package com.gt.adloyaltypointsservice.application.queries.admin.eventtype;

import com.gt.adloyaltypointsservice.application.dto.EventTypeDto;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import com.gt.adloyaltypointsservice.persistence.repositories.EventTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventTypeQueryHandler implements EventTypeQuery {

    private final EventTypeRepository eventTypeRepository;

    public EventTypeQueryHandler(EventTypeRepository eventTypeRepository) {
        this.eventTypeRepository = eventTypeRepository;
    }

    @Override
    public List<EventTypeDto> getAllEventTypes() {
        return this.eventTypeRepository.findAll().stream()
                .map(EventTypeDto::mapFromEntity).toList();
    }

    @Override
    public List<EventTypeDto> getEventTypesByProductId(long productId) {
        return this.eventTypeRepository.findBySourceProductId(productId).stream()
                .map(EventTypeDto::mapFromEntity).toList();
    }

    @Override
    public EventTypeDto getEventTypeBytId(long id) {
        return EventTypeDto.mapFromEntity(
                this.eventTypeRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundError("EventType", id)));
    }
}
