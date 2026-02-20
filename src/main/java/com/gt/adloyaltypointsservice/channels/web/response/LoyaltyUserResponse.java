package com.gt.adloyaltypointsservice.channels.web.response;

import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;

public record LoyaltyUserResponse(Long internalUserId, String  userBusinessId) {

    public static LoyaltyUserResponse fromModel(LoyaltyUserDto dto) {
        return new LoyaltyUserResponse(dto.internalUserId(), dto.userBusinessId());
    }
}
