package com.gt.adloyaltypointsservice.application.queries.transactions.usercurrentpoints;

import com.gt.adloyaltypointsservice.application.exceptions.InsufficientBalanceError;
import com.gt.adloyaltypointsservice.persistence.repositories.UserCurrentPointsRepository;
import org.springframework.stereotype.Service;

@Service
public class UserCurrentPointsQueryHandler implements UserCurrentPointsQuery {

    private final UserCurrentPointsRepository userCurrentPointsRepository;

    public UserCurrentPointsQueryHandler(UserCurrentPointsRepository userCurrentPointsRepository) {
        this.userCurrentPointsRepository = userCurrentPointsRepository;
    }

    @Override
    public int getAvailableBalance(Long internalUserId) {
        return userCurrentPointsRepository.findByInternalUserId(internalUserId)
                .orElseThrow(() -> new InsufficientBalanceError(0, 0))
                .getAvailableBalance();
    }
}
