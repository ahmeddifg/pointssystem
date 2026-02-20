package com.gt.adloyaltypointsservice.application.queries.admin.loyaltyuser;

import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import com.gt.adloyaltypointsservice.persistence.repositories.LoyaltyUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoyaltyUserQueryHandler implements LoyaltyUserQuery {

    private final LoyaltyUserRepository loyaltyUserRepository;

    public LoyaltyUserQueryHandler(LoyaltyUserRepository loyaltyUserRepository) {
        this.loyaltyUserRepository = loyaltyUserRepository;
    }

    @Override
    public List<LoyaltyUserDto> getAllLoyaltyUsers() {
        return this.loyaltyUserRepository.findAll().stream()
                .map(LoyaltyUserDto::mapFromEntity).toList();
    }

    @Override
    public LoyaltyUserDto getLoyaltyUserById(long id) {
        return LoyaltyUserDto.mapFromEntity(
                this.loyaltyUserRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundError("LoyaltyUser", id)));
    }

    @Override
    public LoyaltyUserDto findByUserBusinessId(String userBusinessId) {
        return LoyaltyUserDto.mapFromEntity(
                this.loyaltyUserRepository.findByUserBusinessId(userBusinessId)
                        .orElseThrow(() -> new ResourceNotFoundError("LoyaltyUser", userBusinessId)));
    }
}
