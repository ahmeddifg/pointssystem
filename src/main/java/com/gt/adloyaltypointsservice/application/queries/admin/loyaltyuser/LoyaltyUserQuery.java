package com.gt.adloyaltypointsservice.application.queries.admin.loyaltyuser;

import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;

import java.util.List;

public interface LoyaltyUserQuery {
    List<LoyaltyUserDto> getAllLoyaltyUsers();

    LoyaltyUserDto getLoyaltyUserById(long id);


}
