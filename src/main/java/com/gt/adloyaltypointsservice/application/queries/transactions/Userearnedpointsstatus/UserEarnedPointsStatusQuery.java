package com.gt.adloyaltypointsservice.application.queries.transactions.Userearnedpointsstatus;

import com.gt.adloyaltypointsservice.application.dto.UserEarnedPointsStatusDto;

import java.util.List;

public interface UserEarnedPointsStatusQuery {

    List<UserEarnedPointsStatusDto> findActivePointsByUserForUpdate(Long internalUserId);

    Integer getSumActivePointsForUser(Long userId);
}
