package com.gt.adloyaltypointsservice.application.commands.admin.eventtype;

import com.gt.adloyaltypointsservice.application.dto.EventTypeDto;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateEventTypeCommandDto;
import com.gt.adloyaltypointsservice.persistence.entities.EventTypeEntity;
import com.gt.adloyaltypointsservice.persistence.repositories.EventTypeRepository;
import org.springframework.stereotype.Service;

@Service
public class EventTypeCommandHandler implements EventTypeCommand {

    private final EventTypeRepository eventTypeRepository;

    public EventTypeCommandHandler(EventTypeRepository eventTypeRepository) {
        this.eventTypeRepository = eventTypeRepository;
    }

    @Override
    public EventTypeDto createEventType(CreateEventTypeCommandDto createEventTypeRequest) {
        EventTypeEntity entity = new EventTypeEntity();
        entity.setSourceProductId(createEventTypeRequest.sourceProductId());
        entity.setEventName(createEventTypeRequest.eventName());
        return EventTypeDto.mapFromEntity(this.eventTypeRepository.save(entity));
    }

    @Override
    public EventTypeDto updateEventType(long id, CreateEventTypeCommandDto createEventTypeRequest) {
        EventTypeEntity entity = this.eventTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundError("EventType", id));
        entity.setSourceProductId(createEventTypeRequest.sourceProductId());
        entity.setEventName(createEventTypeRequest.eventName());
        return EventTypeDto.mapFromEntity(this.eventTypeRepository.save(entity));
    }

    @Override
    public void deleteEventType(long id) {
        if (!this.eventTypeRepository.existsById(id)) {
            throw new ResourceNotFoundError("EventType", id);
        }
        this.eventTypeRepository.deleteById(id);
    }
}
