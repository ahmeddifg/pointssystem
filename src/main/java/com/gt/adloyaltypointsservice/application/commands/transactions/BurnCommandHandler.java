package com.gt.adloyaltypointsservice.application.commands.transactions;

import com.gt.adloyaltypointsservice.application.commands.admin.transactionhistory.TransactionHistoryCommand;
import com.gt.adloyaltypointsservice.application.commands.transactions.burnearnedmapping.BurnEarnedMappingCommand;
import com.gt.adloyaltypointsservice.application.commands.transactions.burnearnedoutbox.BurnEarnedOutboxCommand;
import com.gt.adloyaltypointsservice.application.commands.transactions.usercurrentpoints.UserCurrentPointsCommand;
import com.gt.adloyaltypointsservice.application.commands.transactions.userearnedpointsstatus.UserEarnedPointsStatusCommand;
import com.gt.adloyaltypointsservice.application.commands.validators.RuleValidator;
import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.application.exceptions.DuplicateTransactionError;
import com.gt.adloyaltypointsservice.application.exceptions.InsufficientBalanceError;
import com.gt.adloyaltypointsservice.application.exceptions.PointsRuleNotActiveError;
import com.gt.adloyaltypointsservice.application.queries.admin.loyaltyuser.LoyaltyUserQuery;
import com.gt.adloyaltypointsservice.application.queries.admin.transactionhistory.TransactionHistoryQuery;
import com.gt.adloyaltypointsservice.application.queries.transactions.Userearnedpointsstatus.UserEarnedPointsStatusQuery;
import com.gt.adloyaltypointsservice.application.queries.transactions.usercurrentpoints.UserCurrentPointsQuery;
import com.gt.adloyaltypointsservice.application.dto.UserEarnedPointsStatusDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.BurnCommandDto;
import com.gt.adloyaltypointsservice.channels.product.response.BurnResponse;
import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;
import com.gt.adloyaltypointsservice.messaging.publishers.EarnEventPublisher;
import com.gt.adloyaltypointsservice.shared.TransactionType;
import com.gt.adloyaltypointsservice.shared.Utility;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BurnCommandHandler implements BurnCommand {

    private static final Logger log = LoggerFactory.getLogger(BurnCommandHandler.class);
    private final RuleValidator ruleValidator;
    private final EarnEventPublisher earnEventPublisher;
    private final LoyaltyUserQuery loyaltyUserQuery;
    private final TransactionHistoryCommand transactionHistoryCommand;
    private final UserEarnedPointsStatusCommand userEarnedPointsStatusCommand;
    private final UserEarnedPointsStatusQuery userEarnedPointsStatusQuery;
    private final UserCurrentPointsCommand userCurrentPointsCommand;
    private final UserCurrentPointsQuery userCurrentPointsQuery;
    private final BurnEarnedOutboxCommand burnEarnedOutboxCommand;
    private final BurnEarnedMappingCommand burnEarnedMappingCommand;
    private final TransactionHistoryQuery transactionHistoryQuery;

    public BurnCommandHandler(RuleValidator ruleValidator, EarnEventPublisher earnEventPublisher,
                              LoyaltyUserQuery loyaltyUserQuery, TransactionHistoryCommand transactionHistoryCommand,
                              UserEarnedPointsStatusCommand userEarnedPointsStatusCommand,
                              UserEarnedPointsStatusQuery userEarnedPointsStatusQuery,
                              UserCurrentPointsCommand userCurrentPointsCommand,
                              UserCurrentPointsQuery userCurrentPointsQuery,
                              BurnEarnedOutboxCommand burnEarnedOutboxCommand,
                              BurnEarnedMappingCommand burnEarnedMappingCommand,
                              TransactionHistoryQuery transactionHistoryQuery) {
        this.ruleValidator = ruleValidator;
        this.earnEventPublisher = earnEventPublisher;
        this.loyaltyUserQuery = loyaltyUserQuery;
        this.transactionHistoryCommand = transactionHistoryCommand;
        this.userEarnedPointsStatusCommand = userEarnedPointsStatusCommand;
        this.userEarnedPointsStatusQuery = userEarnedPointsStatusQuery;
        this.userCurrentPointsCommand = userCurrentPointsCommand;
        this.userCurrentPointsQuery = userCurrentPointsQuery;
        this.burnEarnedOutboxCommand = burnEarnedOutboxCommand;
        this.burnEarnedMappingCommand = burnEarnedMappingCommand;
        this.transactionHistoryQuery = transactionHistoryQuery;
    }

    @Transactional(rollbackOn = Exception.class)
    @Override
    public BurnResponse burn(BurnCommandDto command) {
        log.info("Burn request received: userBusinessId={}, productTrnRefId={}",
                command.userBusinessId(), command.productTrnRefId());

        // 1. validate the points rule
        EventPointRuleDto eventPointRuleDto = this.ruleValidator.validateRule(
                command.userBusinessId(), command.sourceProductId(), command.eventTypeId(), command.eventSizeId());
        if (!eventPointRuleDto.ruleActive() || eventPointRuleDto.burnPoints()==0) {
            log.warn("Burn rejected – rule not active: ruleId={}, userBusinessId={}",
                    eventPointRuleDto.ruleId(), command.userBusinessId());
            throw new PointsRuleNotActiveError("Burn Command", eventPointRuleDto.ruleId());
        }

        if(!this.transactionHistoryQuery.validateTransaction(command.productTrnRefId(), TransactionType.BURN)){
            throw new DuplicateTransactionError("Transaction ID {"+command.productTrnRefId()+"} already processed");
        }

        String ruleSnapshot = Utility.serializeRuleSnapshot(eventPointRuleDto);

        // 2. Lookup user
        LoyaltyUserDto loyaltyUserDto = this.loyaltyUserQuery.findByUserBusinessId(command.userBusinessId());

        int burnPoints = eventPointRuleDto.burnPoints();
        log.debug("Burn amount from rule: ruleId={}, burnPoints={}", eventPointRuleDto.ruleId(), burnPoints);

        // 3. check user balance if less throw the exception
        int availableBalance = this.userCurrentPointsQuery.getAvailableBalance(loyaltyUserDto.internalUserId());
        if (availableBalance < burnPoints) {
            log.warn("Burn rejected – insufficient balance: userBusinessId={}, available={}, required={}",
                    command.userBusinessId(), availableBalance, burnPoints);
            throw new InsufficientBalanceError(availableBalance, burnPoints);
        }
        log.debug("Balance check passed: available={}, required={}", availableBalance, burnPoints);

        // 4. Load earned buckets in FIFO order, get ordered list
        List<UserEarnedPointsStatusDto> earnedPointStatusBucketsList =
                this.userEarnedPointsStatusQuery.findActivePointsByUserForUpdate(loyaltyUserDto.internalUserId());
        log.debug("Loaded {} earn bucket(s) for FIFO deduction: internalUserId={}",
                earnedPointStatusBucketsList.size(), loyaltyUserDto.internalUserId());

        // 5. FIFO deduction loop
        record DeductionEntry(Long earnPointsId, int deducted) {}
        List<DeductionEntry> deductions = new ArrayList<>();
        int remainingToDeduct = burnPoints;
        for (UserEarnedPointsStatusDto earnedPointStatusBucketsBucket : earnedPointStatusBucketsList) {
            if (remainingToDeduct == 0) break;

            int deduct = Math.min(remainingToDeduct, earnedPointStatusBucketsBucket.pointsEarnedFinal());
            int newPointsEarnedFinal = earnedPointStatusBucketsBucket.pointsEarnedFinal() - deduct;
            String newStatus = newPointsEarnedFinal == 0
                    ? UserEarnedPointsStatusDto.PointsStatusEnum.FULL_REDEEMED.name()
                    : UserEarnedPointsStatusDto.PointsStatusEnum.PARTIALLY_REDEEMED.name();
            UserEarnedPointsStatusDto updatedEarnedPointsStatus = new UserEarnedPointsStatusDto(
                    earnedPointStatusBucketsBucket.earnPointsId(), earnedPointStatusBucketsBucket.earnTrnId(),
                    earnedPointStatusBucketsBucket.pointsEarned(),
                    newPointsEarnedFinal, newStatus,
                    earnedPointStatusBucketsBucket.earnedAt(), earnedPointStatusBucketsBucket.expireAt(),
                    earnedPointStatusBucketsBucket.updatedAt(), earnedPointStatusBucketsBucket.createdAt());
            this.userEarnedPointsStatusCommand.updateBucketStatus(updatedEarnedPointsStatus);
            deductions.add(new DeductionEntry(earnedPointStatusBucketsBucket.earnPointsId(), deduct));
            remainingToDeduct -= deduct;
            log.debug("FIFO deduction: earnPointsId={}, deducted={}, remaining={}, bucketStatus={}",
                    earnedPointStatusBucketsBucket.earnPointsId(), deduct, remainingToDeduct, newStatus);
        }

        if (remainingToDeduct != 0) {
            log.error("Balance inconsistency detected: userBusinessId={}, required={}, undeducted={}",
                    command.userBusinessId(), burnPoints, remainingToDeduct);
            throw new IllegalStateException(
                    "Balance inconsistency: could not fully deduct " + burnPoints + " points");
        }

        // 6. Insert burn transaction record
        EarnTransactionResponse burnTransactionResponse=null;
        try {
             burnTransactionResponse = this.transactionHistoryCommand.saveTransaction(
                    loyaltyUserDto, eventPointRuleDto, ruleSnapshot, command.productTrnRefId(), burnPoints, 0);
            log.debug("Burn transaction saved: transactionId={}", burnTransactionResponse.transactionId());
        }catch (DataIntegrityViolationException  e ){
            throw new DuplicateTransactionError(command.productTrnRefId());
        }
        // 7. Insert (burn earn) mapping rows (lineage)
        for (DeductionEntry entry : deductions) {
            this.burnEarnedMappingCommand.saveBurnEarnedMapping(
                    entry.earnPointsId(), burnTransactionResponse.transactionId(), entry.deducted());
        }

        // 8. Update user's available balance
        this.userCurrentPointsCommand.updateCurrentPoints(loyaltyUserDto.internalUserId(), -burnPoints);

        // 9. Write outbox event (immutable audit / downstream propagation)
        this.burnEarnedOutboxCommand.saveOutboxEvent("BURN", burnTransactionResponse);

        log.info("Burn transaction completed: transactionId={}, userBusinessId={}, pointsBurned={}",
                burnTransactionResponse.transactionId(), command.userBusinessId(), burnPoints);
        return new BurnResponse();
    }
}
