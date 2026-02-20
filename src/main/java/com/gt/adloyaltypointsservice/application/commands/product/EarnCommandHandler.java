package com.gt.adloyaltypointsservice.application.commands.product;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.gt.adloyaltypointsservice.application.commands.admin.transactionhistory.TransactionHistoryCommand;
import com.gt.adloyaltypointsservice.application.commands.validators.RuleValidator;
import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.application.dto.UserProductMappingDto;
import com.gt.adloyaltypointsservice.application.exceptions.PointsRuleNotActiveError;
import com.gt.adloyaltypointsservice.application.queries.admin.loyaltyuser.LoyaltyUserQuery;
import com.gt.adloyaltypointsservice.channels.web.request.EarnRequest;
import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;
import com.gt.adloyaltypointsservice.messaging.publishers.EarnEventPublisher;
import com.gt.adloyaltypointsservice.shared.Utility;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class EarnCommandHandler implements EarnCommand {

    private final RuleValidator ruleValidator;
    private final EarnEventPublisher earnEventPublisher;
    private final LoyaltyUserQuery loyaltyUserQuery;
    private TransactionHistoryCommand transactionHistoryCommand;

    public EarnCommandHandler(RuleValidator ruleValidator ,EarnEventPublisher earnEventPublisher,
                              LoyaltyUserQuery loyaltyUserQuery,TransactionHistoryCommand transactionHistoryCommand) {
        this.ruleValidator = ruleValidator;
        this.earnEventPublisher=earnEventPublisher;
        this.loyaltyUserQuery=loyaltyUserQuery;
        this.transactionHistoryCommand=transactionHistoryCommand;
    }


    @Override
    public EarnTransactionResponse earnSubmitRequest(EarnRequest command) {

        EventPointRuleDto eventPointRuleDto = this.ruleValidator.validateRule(command.userBusinessId(), command.sourceProductId(), command.eventTypeId(), command.eventSizeId());
        if (!eventPointRuleDto.ruleActive())
            throw new PointsRuleNotActiveError("Earn Command", eventPointRuleDto.ruleId());
        try {
            earnEventPublisher.publishEarnEvent(command.userBusinessId(),command);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Transactional
    @Override
    public EarnTransactionResponse earnProcessRequest(EarnRequest command) {

        // 1. Lookup rule
        EventPointRuleDto eventPointRuleDto = this.ruleValidator.validateRule(command.userBusinessId(), command.sourceProductId(), command.eventTypeId(), command.eventSizeId());
        if (!eventPointRuleDto.ruleActive())
            throw new PointsRuleNotActiveError("Earn Command", eventPointRuleDto.ruleId());
        String ruleSnapshot= Utility.serializeRuleSnapshot(eventPointRuleDto);
        // 2. Lookup user
        LoyaltyUserDto loyaltyUserDto=  this.loyaltyUserQuery.findByUserBusinessId(command.userBusinessId());

        // 3. INSERT earn_transaction
        this.transactionHistoryCommand.saveTransaction(loyaltyUserDto,eventPointRuleDto,ruleSnapshot,command.productTrnRefId(),0,eventPointRuleDto.earnPoints());
        // 4. INSERT user_earned_points_status

        // 5. UPDATE user_current_points

        // 6. INSERT outbox event




        return null;
    }




}
