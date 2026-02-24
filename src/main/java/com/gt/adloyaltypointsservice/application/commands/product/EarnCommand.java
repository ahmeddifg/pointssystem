package com.gt.adloyaltypointsservice.application.commands.product;

import com.gt.adloyaltypointsservice.channels.product.request.EarnRequest;
import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;

public interface EarnCommand {
    EarnTransactionResponse earnSubmitRequest(EarnRequest command);
    EarnTransactionResponse earnProcessRequest(EarnRequest command);

}
