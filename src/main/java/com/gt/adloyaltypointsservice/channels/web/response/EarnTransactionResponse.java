package com.gt.adloyaltypointsservice.channels.web.response;

import com.gt.adloyaltypointsservice.persistence.entities.BurnTransactionEntity;
import com.gt.adloyaltypointsservice.persistence.entities.EarnTransactionEntity;

import java.time.Instant;

public record EarnTransactionResponse(
        Long transactionId,
        Long userInternalId,
        Long ruleId,
        Long eventSizeId,
        Long eventTypeId,
        Long sourceProductId,
        int points,
        String productTrnRefId,
        Instant createdAt
) {
    public static EarnTransactionResponse fromEarnEntity(EarnTransactionEntity entity) {
        return new EarnTransactionResponse(
                entity.getEarnTrnId(),
                entity.getUserInternalId(),
                entity.getRuleId(),
                entity.getEventSizeId(),
                entity.getEventTypeId(),
                entity.getSourceProductId(),
                entity.getPointsEarned(),
                entity.getProductTrnRefId(),
                entity.getCreatedAt()
        );
    }

    public static EarnTransactionResponse fromBurnEntity(BurnTransactionEntity entity) {
        return new EarnTransactionResponse(
                entity.getBurnTrnId(),
                entity.getUserInternalId(),
                entity.getRuleId(),
                entity.getEventSizeId(),
                entity.getEventTypeId(),
                entity.getSourceProductId(),
                entity.getPointsBurned(),
                entity.getProductTrnRefId(),
                entity.getCreatedAt()
        );
    }
}
