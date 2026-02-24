package com.gt.adloyaltypointsservice.application.commands.product.usercurrentpoints;

import com.gt.adloyaltypointsservice.application.queries.product.Userearnedpointsstatus.UserEarnedPointsStatusQuery;
import com.gt.adloyaltypointsservice.application.queries.product.Userearnedpointsstatus.UserEarnedPointsStatusQueryHandler;
import com.gt.adloyaltypointsservice.application.queries.product.usercurrentpoints.UserCurrentPointsQuery;
import com.gt.adloyaltypointsservice.persistence.entities.UserCurrentPointsEntity;
import com.gt.adloyaltypointsservice.persistence.repositories.UserCurrentPointsRepository;
import org.springframework.stereotype.Service;

@Service
public class UserCurrentPointsCommandHandler implements UserCurrentPointsCommand {

    private final UserCurrentPointsRepository userCurrentPointsRepository;
    private final UserEarnedPointsStatusQuery userEarnedPointsStatusQuery;

    public UserCurrentPointsCommandHandler(UserCurrentPointsRepository userCurrentPointsRepository, UserEarnedPointsStatusQuery userEarnedPointsStatusQuery ) {
        this.userCurrentPointsRepository = userCurrentPointsRepository;
        this.userEarnedPointsStatusQuery=userEarnedPointsStatusQuery;
    }

    @Override
    public void updateCurrentPoints(Long internalUserId, int pointsDelta) {
        UserCurrentPointsEntity entity = userCurrentPointsRepository
                .findByInternalUserId(internalUserId)
                .orElseGet(() -> {
                    UserCurrentPointsEntity newEntity = new UserCurrentPointsEntity();
                    newEntity.setInternalUserId(internalUserId);
                    newEntity.setAvailableBalance(0);
                    return newEntity;
                });
        entity.setAvailableBalance(this.userEarnedPointsStatusQuery.getSumActivePointsForUser(internalUserId));
        userCurrentPointsRepository.save(entity);
    }
}
