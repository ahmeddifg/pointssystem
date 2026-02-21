package com.gt.adloyaltypointsservice.application.dto;

import com.gt.adloyaltypointsservice.persistence.entities.UserEarnedPointsStatusEntity;

import java.time.Instant;

public record UserEarnedPointsStatusDto(
        Long earnPointsId,
        Long earnTrnId,
        int pointsEarned,
        int pointsEarnedFinal,
        String pointsStatus,
        Instant earnedAt,
        Instant expireAt,
        Instant updatedAt,
        Instant createdAt
) {

    public enum PointsStatusEnum {
        ACTIVE, EXPIRED, FULL_REDEEMED, PARTIALLY_REDEEMED
    }

    public static UserEarnedPointsStatusDto mapFromEntity(UserEarnedPointsStatusEntity entity) {
        return new UserEarnedPointsStatusDto(
                entity.getEarnPointsId(),
                entity.getEarnTrnId(),
                entity.getPointsEarned(),
                entity.getPointsEarnedFinal(),
                entity.getPointsStatus().name(),
                entity.getEarnedAt(),
                entity.getExpireAt(),
                entity.getUpdatedAt(),
                entity.getCreatedAt()
        );
    }
}