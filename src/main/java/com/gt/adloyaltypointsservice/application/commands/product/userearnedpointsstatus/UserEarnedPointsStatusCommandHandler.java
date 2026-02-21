package com.gt.adloyaltypointsservice.application.commands.product.userearnedpointsstatus;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.dto.UserEarnedPointsStatusDto;
import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;
import com.gt.adloyaltypointsservice.persistence.entities.UserEarnedPointsStatusEntity;
import com.gt.adloyaltypointsservice.persistence.repositories.UserEarnedPointsStatusRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class UserEarnedPointsStatusCommandHandler implements UserEarnedPointsStatusCommand {

    private final UserEarnedPointsStatusRepository userEarnedPointsStatusRepository;

    public UserEarnedPointsStatusCommandHandler(UserEarnedPointsStatusRepository userEarnedPointsStatusRepository) {
        this.userEarnedPointsStatusRepository = userEarnedPointsStatusRepository;
    }

    @Override
    public void saveEarnedPointsStatus(EarnTransactionResponse earnTransactionResponse, EventPointRuleDto eventPointRuleDto) {
        UserEarnedPointsStatusEntity entity = new UserEarnedPointsStatusEntity();
        entity.setEarnTrnId(earnTransactionResponse.transactionId());
        entity.setPointsEarned(earnTransactionResponse.points());
        entity.setPointsEarnedFinal(earnTransactionResponse.points());
        entity.setPointsStatus(UserEarnedPointsStatusEntity.PointsStatusEnum.ACTIVE);
        entity.setEarnedAt(Instant.now());
        entity.setExpireAt(Instant.now().plusSeconds((long) eventPointRuleDto.pointsExpirationDays() * 86400));
        userEarnedPointsStatusRepository.save(entity);
    }

    @Override
    public void updateBucketStatus(UserEarnedPointsStatusDto bucket) {
        UserEarnedPointsStatusEntity entity = userEarnedPointsStatusRepository.getReferenceById(bucket.earnPointsId());
        entity.setPointsEarnedFinal(bucket.pointsEarnedFinal());
        entity.setPointsStatus(UserEarnedPointsStatusEntity.PointsStatusEnum.valueOf(bucket.pointsStatus()));
        userEarnedPointsStatusRepository.save(entity);
    }
}
