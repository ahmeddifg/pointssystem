package com.gt.adloyaltypointsservice.application.commands.admin.loyaltyuser;

import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.channels.web.request.CreateLoyaltyUserRequest;

public interface LoyaltyUserCommand {
    LoyaltyUserDto createLoyaltyUser(CreateLoyaltyUserRequest createLoyaltyUserRequest);
}
