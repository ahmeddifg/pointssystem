package com.gt.adloyaltypointsservice.application.commands.transactions.usercurrentpoints;

public interface UserCurrentPointsCommand {

    void updateCurrentPoints(Long internalUserId, int pointsDelta);

}
