package com.gt.adloyaltypointsservice.application.commands.product.usercurrentpoints;

import com.gt.adloyaltypointsservice.persistence.entities.UserCurrentPointsEntity;
import com.gt.adloyaltypointsservice.persistence.repositories.UserCurrentPointsRepository;
import org.springframework.stereotype.Service;

@Service
public class UserCurrentPointsCommandHandler implements UserCurrentPointsCommand {

    private final UserCurrentPointsRepository userCurrentPointsRepository;

    public UserCurrentPointsCommandHandler(UserCurrentPointsRepository userCurrentPointsRepository) {
        this.userCurrentPointsRepository = userCurrentPointsRepository;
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
        entity.setAvailableBalance(entity.getAvailableBalance() + pointsDelta);
        userCurrentPointsRepository.save(entity);
    }
}
