package com.gt.adloyaltypointsservice.application.commands.product;

import com.gt.adloyaltypointsservice.application.commands.admin.transactionhistory.TransactionHistoryCommand;
import com.gt.adloyaltypointsservice.application.commands.product.burnearnedmapping.BurnEarnedMappingCommand;
import com.gt.adloyaltypointsservice.application.commands.product.burnearnedoutbox.BurnEarnedOutboxCommand;
import com.gt.adloyaltypointsservice.application.commands.product.usercurrentpoints.UserCurrentPointsCommand;
import com.gt.adloyaltypointsservice.application.commands.product.userearnedpointsstatus.UserEarnedPointsStatusCommand;
import com.gt.adloyaltypointsservice.application.commands.validators.RuleValidator;
import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.application.exceptions.InsufficientBalanceError;
import com.gt.adloyaltypointsservice.application.exceptions.PointsRuleNotActiveError;
import com.gt.adloyaltypointsservice.application.queries.admin.loyaltyuser.LoyaltyUserQuery;
import com.gt.adloyaltypointsservice.application.queries.product.Userearnedpointsstatus.UserEarnedPointsStatusQuery;
import com.gt.adloyaltypointsservice.application.queries.product.usercurrentpoints.UserCurrentPointsQuery;
import com.gt.adloyaltypointsservice.application.dto.UserEarnedPointsStatusDto;
import com.gt.adloyaltypointsservice.channels.web.request.BurnRequest;
import com.gt.adloyaltypointsservice.channels.web.response.BurnResponse;
import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;
import com.gt.adloyaltypointsservice.messaging.publishers.EarnEventPublisher;
import com.gt.adloyaltypointsservice.shared.Utility;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BurnCommandHandler implements BurnCommand {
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

    public BurnCommandHandler(RuleValidator ruleValidator, EarnEventPublisher earnEventPublisher,
                              LoyaltyUserQuery loyaltyUserQuery, TransactionHistoryCommand transactionHistoryCommand,
                              UserEarnedPointsStatusCommand userEarnedPointsStatusCommand,
                              UserEarnedPointsStatusQuery userEarnedPointsStatusQuery,
                              UserCurrentPointsCommand userCurrentPointsCommand,
                              UserCurrentPointsQuery userCurrentPointsQuery,
                              BurnEarnedOutboxCommand burnEarnedOutboxCommand,
                              BurnEarnedMappingCommand burnEarnedMappingCommand) {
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
    }

    @Transactional
    @Override
    public BurnResponse burn(BurnRequest command) {
        // 1. validate the points rule
        EventPointRuleDto eventPointRuleDto = this.ruleValidator.validateRule(
                command.userBusinessId(), command.sourceProductId(), command.eventTypeId(), command.eventSizeId());
        if (!eventPointRuleDto.ruleActive())
            throw new PointsRuleNotActiveError("Burn Command", eventPointRuleDto.ruleId());
        String ruleSnapshot = Utility.serializeRuleSnapshot(eventPointRuleDto);

        // 2. Lookup user
        LoyaltyUserDto loyaltyUserDto = this.loyaltyUserQuery.findByUserBusinessId(command.userBusinessId());

        int burnPoints = eventPointRuleDto.burnPoints();

        // 3. check user balance if less throw the exception
        int availableBalance = this.userCurrentPointsQuery.getAvailableBalance(loyaltyUserDto.internalUserId());
        if (availableBalance < burnPoints)
            throw new InsufficientBalanceError(availableBalance, burnPoints);

        // 4. Load earned buckets in FIFO order, get ordered list
        List<UserEarnedPointsStatusDto> earnedPointStatusBucketsList =
                this.userEarnedPointsStatusQuery.findActiveByUserForUpdate(loyaltyUserDto.internalUserId());

        // 5. FIFO deduction loop
        record DeductionEntry(Long earnPointsId, int deducted) {}
        List<DeductionEntry> deductions = new ArrayList<>();
        //overall what is required to deduct
        int remainingToDeduct = burnPoints;
        for (UserEarnedPointsStatusDto earnedPointStatusBucketsBucket : earnedPointStatusBucketsList) {
            if (remainingToDeduct == 0) break;

            int deduct = Math.min(remainingToDeduct, earnedPointStatusBucketsBucket.pointsEarnedFinal());
            int newPointsEarnedFinal = earnedPointStatusBucketsBucket.pointsEarnedFinal() - deduct;
            String newStatus = newPointsEarnedFinal == 0
                    ? UserEarnedPointsStatusDto.PointsStatusEnum.FULL_REDEEMED.name()
                    : UserEarnedPointsStatusDto.PointsStatusEnum.PARTIALLY_REDEEMED.name();
            UserEarnedPointsStatusDto updatedEarnedPointsStatus = new UserEarnedPointsStatusDto(
                    earnedPointStatusBucketsBucket.earnPointsId(), earnedPointStatusBucketsBucket.earnTrnId(), earnedPointStatusBucketsBucket.pointsEarned(),
                    newPointsEarnedFinal, newStatus,
                    earnedPointStatusBucketsBucket.earnedAt(), earnedPointStatusBucketsBucket.expireAt(),
                    earnedPointStatusBucketsBucket.updatedAt(), earnedPointStatusBucketsBucket.createdAt());
            this.userEarnedPointsStatusCommand.updateBucketStatus(updatedEarnedPointsStatus);
            //update the list of deductions list
            deductions.add(new DeductionEntry(earnedPointStatusBucketsBucket.earnPointsId(), deduct));
            remainingToDeduct -= deduct;
        }

        if (remainingToDeduct != 0)
            throw new IllegalStateException(
                    "Balance inconsistency: could not fully deduct " + burnPoints + " points");

        // 6. Insert burn transaction record
        EarnTransactionResponse burnTransactionResponse = this.transactionHistoryCommand.saveTransaction(
                loyaltyUserDto, eventPointRuleDto, ruleSnapshot, command.productTrnRefId(), burnPoints, 0);

        // 7. Insert (burn earn) mapping rows (lineage)
        for (DeductionEntry entry : deductions) {
            this.burnEarnedMappingCommand.saveBurnEarnedMapping(
                    entry.earnPointsId(), burnTransactionResponse.transactionId(), entry.deducted());
        }

        // 8. Update user's available balance
        this.userCurrentPointsCommand.updateCurrentPoints(loyaltyUserDto.internalUserId(), -burnPoints);

        // 9. Write outbox event (immutable audit / downstream propagation)
        this.burnEarnedOutboxCommand.saveOutboxEvent("BURN", burnTransactionResponse);

        return new BurnResponse();
    }
}
