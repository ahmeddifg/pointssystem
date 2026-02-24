package com.gt.adloyaltypointsservice.application.commands.admin.eventpointrule;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateEventPointRuleCommandDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.UpdateEventPointRuleCommandDto;
import com.gt.adloyaltypointsservice.persistence.entities.EventPointRuleEntity;
import com.gt.adloyaltypointsservice.persistence.repositories.EventPointRuleRepository;
import org.springframework.stereotype.Service;

@Service
public class EventPointRuleCommandHandler implements EventPointRuleCommand {

    private final EventPointRuleRepository eventPointRuleRepository;

    public EventPointRuleCommandHandler(EventPointRuleRepository eventPointRuleRepository) {
        this.eventPointRuleRepository = eventPointRuleRepository;
    }

    @Override
    public EventPointRuleDto createEventPointRule(CreateEventPointRuleCommandDto createEventPointRuleRequest) {
        EventPointRuleEntity entity = new EventPointRuleEntity();
        entity.setSourceProductId(createEventPointRuleRequest.sourceProductId());
        entity.setEventTypeId(createEventPointRuleRequest.eventTypeId());
        entity.setEventSizeId(createEventPointRuleRequest.eventSizeId());
        entity.setEarnPoints(createEventPointRuleRequest.earnPoints());
        entity.setBurnPoints(createEventPointRuleRequest.burnPoints());
        entity.setRuleActive(createEventPointRuleRequest.ruleActive());
        entity.setPointsExpirationDays(createEventPointRuleRequest.pointsExpirationDays());
        entity.setCreatedBy(createEventPointRuleRequest.createdBy());
        return EventPointRuleDto.mapFromEntity(this.eventPointRuleRepository.save(entity));
    }

    @Override
    public EventPointRuleDto updateEventPointRule(long id, UpdateEventPointRuleCommandDto updateEventPointRuleRequest) {
        EventPointRuleEntity entity = this.eventPointRuleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundError("EventPointRule", id));
        if (updateEventPointRuleRequest.earnPoints() != null) {
            entity.setEarnPoints(updateEventPointRuleRequest.earnPoints());
        }
        if (updateEventPointRuleRequest.burnPoints() != null) {
            entity.setBurnPoints(updateEventPointRuleRequest.burnPoints());
        }
        if (updateEventPointRuleRequest.ruleActive() != null) {
            entity.setRuleActive(updateEventPointRuleRequest.ruleActive());
        }
        if (updateEventPointRuleRequest.pointsExpirationDays() != null) {
            entity.setPointsExpirationDays(updateEventPointRuleRequest.pointsExpirationDays());
        }
        return EventPointRuleDto.mapFromEntity(this.eventPointRuleRepository.save(entity));
    }

    @Override
    public void deleteEventPointRule(long id) {
        if (!this.eventPointRuleRepository.existsById(id)) {
            throw new ResourceNotFoundError("EventPointRule", id);
        }
        this.eventPointRuleRepository.deleteById(id);
    }
}
