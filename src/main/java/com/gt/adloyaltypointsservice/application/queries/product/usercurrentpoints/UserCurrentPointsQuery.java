package com.gt.adloyaltypointsservice.application.queries.product.usercurrentpoints;

public interface UserCurrentPointsQuery {

    int getAvailableBalance(Long internalUserId);
}
