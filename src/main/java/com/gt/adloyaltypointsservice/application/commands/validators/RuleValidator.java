package com.gt.adloyaltypointsservice.application.commands.validators;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.application.dto.UserProductMappingDto;
import com.gt.adloyaltypointsservice.channels.web.request.BurnRequest;
import com.gt.adloyaltypointsservice.channels.web.request.EarnRequest;

public interface RuleValidator {
    EventPointRuleDto validateRule(String userBusinessId, Long sourceProductId, Long eventTypeId, Long eventSizeId);
}

