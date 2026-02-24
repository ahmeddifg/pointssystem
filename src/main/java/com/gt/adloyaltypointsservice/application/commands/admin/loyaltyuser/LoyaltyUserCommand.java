package com.gt.adloyaltypointsservice.application.commands.admin.loyaltyuser;

import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateLoyaltyUserCommandDto;

public interface LoyaltyUserCommand {
    LoyaltyUserDto createLoyaltyUser(CreateLoyaltyUserCommandDto command);
}
