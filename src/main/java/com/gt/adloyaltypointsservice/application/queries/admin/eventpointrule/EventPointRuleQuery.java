package com.gt.adloyaltypointsservice.application.queries.admin.eventpointrule;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;

import java.util.List;
import java.util.Optional;

public interface EventPointRuleQuery {
    List<EventPointRuleDto> getAllEventPointRules();

    EventPointRuleDto getEventPointRuleById(long id);

    List<EventPointRuleDto> getEventPointRulesBySourceProductId(Long sourceProductId);

    EventPointRuleDto getEventPointRulesBySourceProductIdAndEventTypeIdAndEventSizeId(Long sourceProductId, Long eventTypeId, Long eventSizeId);
}
