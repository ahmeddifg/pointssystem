package com.gt.adloyaltypointsservice.application.commands.admin.loyaltyuser;

import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateLoyaltyUserCommandDto;
import com.gt.adloyaltypointsservice.persistence.entities.LoyaltyUserEntity;
import com.gt.adloyaltypointsservice.persistence.repositories.LoyaltyUserRepository;
import org.springframework.stereotype.Service;

@Service
public class LoyaltyUserCommandHandler implements LoyaltyUserCommand {

    private final LoyaltyUserRepository loyaltyUserRepository;

    public LoyaltyUserCommandHandler(LoyaltyUserRepository loyaltyUserRepository) {
        this.loyaltyUserRepository = loyaltyUserRepository;
    }

    @Override
    public LoyaltyUserDto createLoyaltyUser(CreateLoyaltyUserCommandDto createLoyaltyUserRequest) {
        LoyaltyUserEntity entity = new LoyaltyUserEntity();
        entity.setUserBusinessId(createLoyaltyUserRequest.userBusinessId());
        return LoyaltyUserDto.mapFromEntity(this.loyaltyUserRepository.save(entity));
    }
}
