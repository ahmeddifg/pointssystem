package com.gt.adloyaltypointsservice.application.commands.admin.transactionhistory;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;
import com.gt.adloyaltypointsservice.persistence.entities.BurnTransactionEntity;
import com.gt.adloyaltypointsservice.persistence.entities.EarnTransactionEntity;
import com.gt.adloyaltypointsservice.persistence.repositories.BurnEarnedOutboxRepository;
import com.gt.adloyaltypointsservice.persistence.repositories.BurnTransactionRepository;
import com.gt.adloyaltypointsservice.persistence.repositories.EarnTransactionRepository;
import org.springframework.stereotype.Service;

@Service
public class TransactionHistoryCommandHandler implements TransactionHistoryCommand {

    private final BurnTransactionRepository burnTransactionRepository;
    private final EarnTransactionRepository earnTransactionRepository;

    public TransactionHistoryCommandHandler(BurnTransactionRepository burnTransactionRepository, EarnTransactionRepository earnTransactionRepository){
        this.burnTransactionRepository=burnTransactionRepository;
        this.earnTransactionRepository=earnTransactionRepository;
    }

    @Override
    public EarnTransactionResponse saveTransaction(LoyaltyUserDto loyaltyUserDto, EventPointRuleDto eventPointRuleDto, String ruleSnapshot, String productTrnRefId, int pointsBurned, int pointsEarned) {
        if(pointsBurned>0){
            // create
            BurnTransactionEntity burnTransactionEntity = new BurnTransactionEntity();
            burnTransactionEntity.setUserInternalId(loyaltyUserDto.internalUserId());
            burnTransactionEntity.setRuleId(eventPointRuleDto.ruleId());
            burnTransactionEntity.setEventSizeId(eventPointRuleDto.eventSizeId());
            burnTransactionEntity.setEventTypeId(eventPointRuleDto.eventTypeId());
            burnTransactionEntity.setSourceProductId(eventPointRuleDto.sourceProductId());
            burnTransactionEntity.setPointsBurned(pointsBurned);
            burnTransactionEntity.setProductTrnRefId(productTrnRefId);
            burnTransactionEntity.setRuleSnapshot(ruleSnapshot);
            burnTransactionRepository.save(burnTransactionEntity);
            return EarnTransactionResponse.fromBurnEntity(this.burnTransactionRepository.save(burnTransactionEntity));
        } else if (pointsEarned > 0) {
            EarnTransactionEntity earnTransactionEntity = new EarnTransactionEntity();
            earnTransactionEntity.setUserInternalId(loyaltyUserDto.internalUserId());
            earnTransactionEntity.setRuleId(eventPointRuleDto.ruleId());
            earnTransactionEntity.setEventSizeId(eventPointRuleDto.eventSizeId());
            earnTransactionEntity.setEventTypeId(eventPointRuleDto.eventTypeId());
            earnTransactionEntity.setSourceProductId(eventPointRuleDto.sourceProductId());
            earnTransactionEntity.setPointsEarned(pointsEarned);
            earnTransactionEntity.setProductTrnRefId(productTrnRefId);
            earnTransactionEntity.setRuleSnapshot(ruleSnapshot);
            earnTransactionRepository.save(earnTransactionEntity);
            return EarnTransactionResponse.fromEarnEntity(this.earnTransactionRepository.save(earnTransactionEntity));
        }else
        return null;
    }
}
