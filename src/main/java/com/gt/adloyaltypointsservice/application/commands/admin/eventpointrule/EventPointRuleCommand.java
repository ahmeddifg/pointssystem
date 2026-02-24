package com.gt.adloyaltypointsservice.application.commands.admin.eventpointrule;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateEventPointRuleCommandDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.UpdateEventPointRuleCommandDto;

public interface EventPointRuleCommand {
    EventPointRuleDto createEventPointRule(CreateEventPointRuleCommandDto command);

    EventPointRuleDto updateEventPointRule(long id, UpdateEventPointRuleCommandDto command);

    void deleteEventPointRule(long id);
}
