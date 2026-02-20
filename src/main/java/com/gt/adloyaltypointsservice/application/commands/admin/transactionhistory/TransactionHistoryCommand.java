package com.gt.adloyaltypointsservice.application.commands.admin.transactionhistory;

import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import com.gt.adloyaltypointsservice.application.dto.LoyaltyUserDto;
import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;

public interface TransactionHistoryCommand {

    EarnTransactionResponse saveTransaction(LoyaltyUserDto loyaltyUserDto,
                                             EventPointRuleDto eventPointRuleDto,String ruleSnapshot,String productTrnRefId, int pointsBurned, int  pointsEarned);
}
