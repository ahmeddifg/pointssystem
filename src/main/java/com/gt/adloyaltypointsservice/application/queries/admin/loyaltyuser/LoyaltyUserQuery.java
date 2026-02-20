package com.gt.adloyaltypointsservice.application.queries.admin.loyaltyuser;

import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;

import java.util.List;
import java.util.Optional;

public interface LoyaltyUserQuery {
    List<LoyaltyUserDto> getAllLoyaltyUsers();

    LoyaltyUserDto getLoyaltyUserById(long id);
    LoyaltyUserDto findByUserBusinessId(String userBusinessId);
}