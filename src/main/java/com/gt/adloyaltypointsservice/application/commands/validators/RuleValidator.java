package com.gt.adloyaltypointsservice.application.commands.validators;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;

public interface RuleValidator {
    EventPointRuleDto validateRule(String userBusinessId, Long sourceProductId, Long eventTypeId, Long eventSizeId);
}

