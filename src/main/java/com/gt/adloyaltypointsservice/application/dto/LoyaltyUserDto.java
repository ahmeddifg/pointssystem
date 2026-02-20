package com.gt.adloyaltypointsservice.application.dto;

import com.gt.adloyaltypointsservice.persistence.entities.LoyaltyUserEntity;

public record LoyaltyUserDto(Long internalUserId, String userBusinessId) {

    public static LoyaltyUserDto mapFromEntity(LoyaltyUserEntity loyaltyUserEntity) {
        return new LoyaltyUserDto(
                loyaltyUserEntity.getInternalUserId(),
                loyaltyUserEntity.getUserBusinessId()
        );
    }
}