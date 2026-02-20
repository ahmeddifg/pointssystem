package com.gt.adloyaltypointsservice.application.commands.admin.eventpointrule;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.channels.web.request.CreateEventPointRuleRequest;
import com.gt.adloyaltypointsservice.channels.web.request.UpdateEventPointRuleRequest;

public interface EventPointRuleCommand {
    EventPointRuleDto createEventPointRule(CreateEventPointRuleRequest createEventPointRuleRequest);

    EventPointRuleDto updateEventPointRule(long id, UpdateEventPointRuleRequest updateEventPointRuleRequest);

    void deleteEventPointRule(long id);
}
