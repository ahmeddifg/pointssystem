package com.gt.adloyaltypointsservice.application.queries.transactions.Balance;

import com.gt.adloyaltypointsservice.application.dto.BalanceDto;
import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import com.gt.adloyaltypointsservice.application.queries.admin.loyaltyuser.LoyaltyUserQuery;
import com.gt.adloyaltypointsservice.persistence.entities.UserCurrentPointsEntity;
import com.gt.adloyaltypointsservice.persistence.repositories.UserCurrentPointsRepository;
import org.springframework.stereotype.Service;

@Service
public class BalanceQueryHandler implements BalanceQuery {
    private UserCurrentPointsRepository userCurrentPointsRepository;
    private LoyaltyUserQuery loyaltyUserQuery;

    public BalanceQueryHandler(UserCurrentPointsRepository userCurrentPointsRepository, LoyaltyUserQuery loyaltyUserQuery) {
        this.userCurrentPointsRepository = userCurrentPointsRepository;
        this.loyaltyUserQuery = loyaltyUserQuery;
    }
    @Override
    public BalanceDto getUserBalanceByUserBusinessId(String userBusinessId) {
        LoyaltyUserDto loyaltyUserDto = this.loyaltyUserQuery.findByUserBusinessId(userBusinessId);
        UserCurrentPointsEntity userCurrentPointsEntity=this.userCurrentPointsRepository
                .findByInternalUserId(loyaltyUserDto.internalUserId())
                .orElseThrow(() -> new ResourceNotFoundError("There is no user balance defined for this user", userBusinessId)
                );
        return new BalanceDto(userCurrentPointsEntity.getAvailableBalance(),userCurrentPointsEntity.getInternalUserId());
    }

}
