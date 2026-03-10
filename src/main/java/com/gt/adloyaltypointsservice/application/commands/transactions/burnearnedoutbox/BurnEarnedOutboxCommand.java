package com.gt.adloyaltypointsservice.application.commands.transactions.burnearnedoutbox;

import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;

public interface BurnEarnedOutboxCommand {

    void saveOutboxEvent(String eventType, EarnTransactionResponse earnTransactionResponse);
}
