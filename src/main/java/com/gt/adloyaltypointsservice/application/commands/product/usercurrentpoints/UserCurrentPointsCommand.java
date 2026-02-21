package com.gt.adloyaltypointsservice.application.commands.product.usercurrentpoints;

public interface UserCurrentPointsCommand {

    void updateCurrentPoints(Long internalUserId, int pointsDelta);

}
