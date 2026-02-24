package com.gt.adloyaltypointsservice.application.queries.product.Userearnedpointsstatus;

import com.gt.adloyaltypointsservice.application.dto.UserEarnedPointsStatusDto;
import com.gt.adloyaltypointsservice.persistence.repositories.UserEarnedPointsStatusRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserEarnedPointsStatusQueryHandler implements UserEarnedPointsStatusQuery {

    private final UserEarnedPointsStatusRepository userEarnedPointsStatusRepository;

    public UserEarnedPointsStatusQueryHandler(UserEarnedPointsStatusRepository userEarnedPointsStatusRepository) {
        this.userEarnedPointsStatusRepository = userEarnedPointsStatusRepository;
    }

    @Override
    public List<UserEarnedPointsStatusDto> findActivePointsByUserForUpdate(Long internalUserId) {
        return userEarnedPointsStatusRepository.findActiveByUserForUpdate(internalUserId)
                .stream()
                .map(UserEarnedPointsStatusDto::mapFromEntity)
                .toList();
    }

    public Integer getSumActivePointsForUser(Long userId){
        return this.userEarnedPointsStatusRepository.getSumActivePointsForUser(userId);
    }
}
