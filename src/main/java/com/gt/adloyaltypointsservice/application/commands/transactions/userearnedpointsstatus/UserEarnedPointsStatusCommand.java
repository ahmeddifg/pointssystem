package com.gt.adloyaltypointsservice.application.commands.transactions.userearnedpointsstatus;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.dto.UserEarnedPointsStatusDto;
import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;

public interface UserEarnedPointsStatusCommand {

    void saveEarnedPointsStatus(EarnTransactionResponse earnTransactionResponse, EventPointRuleDto eventPointRuleDto);

    void updateBucketStatus(UserEarnedPointsStatusDto bucket);
}
