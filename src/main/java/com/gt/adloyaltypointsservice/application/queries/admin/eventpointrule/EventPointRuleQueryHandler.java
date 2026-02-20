package com.gt.adloyaltypointsservice.application.queries.admin.eventpointrule;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import com.gt.adloyaltypointsservice.persistence.repositories.EventPointRuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventPointRuleQueryHandler implements EventPointRuleQuery {

    private final EventPointRuleRepository eventPointRuleRepository;

    public EventPointRuleQueryHandler(EventPointRuleRepository eventPointRuleRepository) {
        this.eventPointRuleRepository = eventPointRuleRepository;
    }

    @Override
    public List<EventPointRuleDto> getAllEventPointRules() {
        return this.eventPointRuleRepository.findAll().stream()
                .map(EventPointRuleDto::mapFromEntity).toList();
    }

    @Override
    public EventPointRuleDto getEventPointRuleById(long id) {
        return EventPointRuleDto.mapFromEntity(
                this.eventPointRuleRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundError("EventPointRule", id)));
    }

    @Override
    public EventPointRuleDto getEventPointRulesBySourceProductIdAndEventTypeIdAndEventSizeId(Long sourceProductId, Long eventTypeId, Long eventSizeId) {
        return EventPointRuleDto.mapFromEntity(this.eventPointRuleRepository.findBySourceProductIdAndEventTypeIdAndEventSizeId(sourceProductId, eventTypeId, eventSizeId)
                .orElseThrow(() -> new ResourceNotFoundError("EventPointRule", sourceProductId)));
    }

    @Override
    public List<EventPointRuleDto> getEventPointRulesBySourceProductId(Long sourceProductId) {
        return this.eventPointRuleRepository.findBySourceProductId(sourceProductId).stream()
                .map(EventPointRuleDto::mapFromEntity).toList();
    }
}
