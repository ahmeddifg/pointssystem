package com.gt.adloyaltypointsservice.application.commands.product.burnearnedoutbox;

import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;

public interface BurnEarnedOutboxCommand {

    void saveOutboxEvent(String eventType, EarnTransactionResponse earnTransactionResponse);
}
