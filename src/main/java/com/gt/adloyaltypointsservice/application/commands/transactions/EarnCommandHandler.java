package com.gt.adloyaltypointsservice.application.commands.transactions;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.gt.adloyaltypointsservice.application.commands.admin.transactionhistory.TransactionHistoryCommand;
import com.gt.adloyaltypointsservice.application.commands.transactions.burnearnedoutbox.BurnEarnedOutboxCommand;
import com.gt.adloyaltypointsservice.application.commands.transactions.usercurrentpoints.UserCurrentPointsCommand;
import com.gt.adloyaltypointsservice.application.commands.transactions.userearnedpointsstatus.UserEarnedPointsStatusCommand;
import com.gt.adloyaltypointsservice.application.commands.validators.RuleValidator;
import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.application.exceptions.DuplicateTransactionError;
import com.gt.adloyaltypointsservice.application.exceptions.PointsRuleNotActiveError;
import com.gt.adloyaltypointsservice.application.queries.admin.loyaltyuser.LoyaltyUserQuery;
import com.gt.adloyaltypointsservice.application.queries.admin.transactionhistory.TransactionHistoryQuery;
import com.gt.adloyaltypointsservice.application.dto.commanddto.EarnCommandDto;
import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;
import com.gt.adloyaltypointsservice.messaging.publishers.EarnEventPublisher;
import com.gt.adloyaltypointsservice.shared.TransactionType;
import com.gt.adloyaltypointsservice.shared.Utility;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EarnCommandHandler implements EarnCommand {

    private static final Logger log = LoggerFactory.getLogger(EarnCommandHandler.class);

    private final RuleValidator ruleValidator;
    private final EarnEventPublisher earnEventPublisher;
    private final LoyaltyUserQuery loyaltyUserQuery;
    private final TransactionHistoryCommand transactionHistoryCommand;
    private final TransactionHistoryQuery transactionHistoryQuery;
    private final UserEarnedPointsStatusCommand userEarnedPointsStatusCommand;
    private final UserCurrentPointsCommand userCurrentPointsCommand;
    private final BurnEarnedOutboxCommand burnEarnedOutboxCommand;

    public EarnCommandHandler(RuleValidator ruleValidator, EarnEventPublisher earnEventPublisher,
                              LoyaltyUserQuery loyaltyUserQuery, TransactionHistoryCommand transactionHistoryCommand,
                              UserEarnedPointsStatusCommand userEarnedPointsStatusCommand,
                              UserCurrentPointsCommand userCurrentPointsCommand,
                              BurnEarnedOutboxCommand burnEarnedOutboxCommand,
                              TransactionHistoryQuery transactionHistoryQuery) {
        this.ruleValidator = ruleValidator;
        this.earnEventPublisher = earnEventPublisher;
        this.loyaltyUserQuery = loyaltyUserQuery;
        this.transactionHistoryCommand = transactionHistoryCommand;
        this.userEarnedPointsStatusCommand = userEarnedPointsStatusCommand;
        this.userCurrentPointsCommand = userCurrentPointsCommand;
        this.burnEarnedOutboxCommand = burnEarnedOutboxCommand;
        this.transactionHistoryQuery=transactionHistoryQuery;
    }


    @Override
    public void earnSubmitRequest(EarnCommandDto command) {
        log.info("Earn submit request received: userBusinessId={}, sourceProductId={}, eventTypeId={}, eventSizeId={}",
                command.userBusinessId(), command.sourceProductId(), command.eventTypeId(), command.eventSizeId());

        EventPointRuleDto eventPointRuleDto = this.ruleValidator.validateRule(
                command.userBusinessId(), command.sourceProductId(), command.eventTypeId(), command.eventSizeId());

        if (!eventPointRuleDto.ruleActive() || eventPointRuleDto.earnPoints()==0) {
            log.warn("Earn submit rejected – rule not active: ruleId={}, userBusinessId={}",
                    eventPointRuleDto.ruleId(), command.userBusinessId());
            throw new PointsRuleNotActiveError("Earn Command", eventPointRuleDto.ruleId());
        }

        if(!this.transactionHistoryQuery.validateTransaction(command.productTrnRefId(), TransactionType.EARN)){
            throw new DuplicateTransactionError("Transaction ID {"+command.productTrnRefId()+"} already processed");
        }

        try {
            earnEventPublisher.publishEarnEvent(command.userBusinessId(), command);
            log.debug("Earn event published to Kafka: userBusinessId={}", command.userBusinessId());
        } catch (JsonProcessingException e) {
            log.error("Failed to serialize earn event for Kafka: userBusinessId={}", command.userBusinessId(), e);
            throw new RuntimeException(e);
        }
    }

    @Transactional(rollbackOn = Exception.class)
    @Override
    public void earnProcessRequest(EarnCommandDto command) {
        log.info("Processing earn transaction: userBusinessId={}, productTrnRefId={}",
                command.userBusinessId(), command.productTrnRefId());

        // 1. Lookup rule
        EventPointRuleDto eventPointRuleDto = this.ruleValidator.validateRule(
                command.userBusinessId(), command.sourceProductId(), command.eventTypeId(), command.eventSizeId());
        if (!eventPointRuleDto.ruleActive() || eventPointRuleDto.earnPoints()==0) {
            log.warn("Earn process rejected – rule not active: ruleId={}, userBusinessId={}",
                    eventPointRuleDto.ruleId(), command.userBusinessId());
            throw new PointsRuleNotActiveError("Earn Command", eventPointRuleDto.ruleId());
        }
        String ruleSnapshot = Utility.serializeRuleSnapshot(eventPointRuleDto);
        log.debug("Rule validated: ruleId={}, earnPoints={}", eventPointRuleDto.ruleId(), eventPointRuleDto.earnPoints());

        // 2. Lookup user
        LoyaltyUserDto loyaltyUserDto = this.loyaltyUserQuery.findByUserBusinessId(command.userBusinessId());

        // 3. INSERT earn_transaction
        EarnTransactionResponse earnTransactionResponse = this.transactionHistoryCommand.saveTransaction(
                loyaltyUserDto, eventPointRuleDto, ruleSnapshot, command.productTrnRefId(), 0, eventPointRuleDto.earnPoints());
        log.debug("Earn transaction saved: transactionId={}", earnTransactionResponse.transactionId());

        // 4. INSERT user_earned_points_status
        this.userEarnedPointsStatusCommand.saveEarnedPointsStatus(earnTransactionResponse, eventPointRuleDto);

        // 5. UPDATE user_current_points
        this.userCurrentPointsCommand.updateCurrentPoints(loyaltyUserDto.internalUserId(), eventPointRuleDto.earnPoints());

        // 6. INSERT outbox event
        this.burnEarnedOutboxCommand.saveOutboxEvent("EARN", earnTransactionResponse);

        log.info("Earn transaction completed: transactionId={}, userBusinessId={}, pointsEarned={}",
                earnTransactionResponse.transactionId(), command.userBusinessId(), eventPointRuleDto.earnPoints());
    }


}
