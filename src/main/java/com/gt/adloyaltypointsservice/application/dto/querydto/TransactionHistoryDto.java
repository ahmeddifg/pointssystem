package com.gt.adloyaltypointsservice.application.dto.querydto;

import com.gt.adloyaltypointsservice.persistence.entities.BurnTransactionEntity;
import com.gt.adloyaltypointsservice.persistence.entities.EarnTransactionEntity;

import java.time.Instant;

public record TransactionHistoryDto(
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
    public static TransactionHistoryDto fromEarnEntity(EarnTransactionEntity entity) {
        return new TransactionHistoryDto(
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

    public static TransactionHistoryDto fromBurnEntity(BurnTransactionEntity entity) {
        return new TransactionHistoryDto(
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
