package com.gt.adloyaltypointsservice.application.commands.validators;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.application.dto.UserProductMappingDto;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import com.gt.adloyaltypointsservice.application.queries.admin.eventpointrule.EventPointRuleQuery;
import com.gt.adloyaltypointsservice.application.queries.admin.loyaltyuser.LoyaltyUserQuery;
import com.gt.adloyaltypointsservice.application.queries.admin.userproductmapping.UserProductMappingQuery;
import org.springframework.stereotype.Service;

@Service
public class RuleValidatorHandler  implements RuleValidator{
    private final LoyaltyUserQuery loyaltyUserQuery;
    private final UserProductMappingQuery userProductMappingQuery;
    private final EventPointRuleQuery eventPointRuleQuery;


    public RuleValidatorHandler(LoyaltyUserQuery loyaltyUserQuery, UserProductMappingQuery userProductMappingQuery, EventPointRuleQuery eventPointRuleQuery){
        this.loyaltyUserQuery = loyaltyUserQuery;
        this.userProductMappingQuery = userProductMappingQuery;
        this.eventPointRuleQuery=eventPointRuleQuery;
    }

//    Validate user exists
//    Validate user-product mapping exists
//    Validate rule exists and is active
    @Override
    public EventPointRuleDto validateRule(String userBusinessId, Long sourceProductId, Long eventTypeId, Long eventSizeId) {
        LoyaltyUserDto loyaltyUserDto=  this.loyaltyUserQuery.findByUserBusinessId(userBusinessId);
        this.userProductMappingQuery.findBySourceProductIdAndUserInternalId(sourceProductId,loyaltyUserDto.internalUserId());
        return this.eventPointRuleQuery.getEventPointRulesBySourceProductIdAndEventTypeIdAndEventSizeId(sourceProductId,eventTypeId,eventSizeId);
    }
}
