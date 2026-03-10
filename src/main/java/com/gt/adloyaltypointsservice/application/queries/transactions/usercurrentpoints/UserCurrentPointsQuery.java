package com.gt.adloyaltypointsservice.application.queries.transactions.usercurrentpoints;

public interface UserCurrentPointsQuery {

    int getAvailableBalance(Long internalUserId);
}
