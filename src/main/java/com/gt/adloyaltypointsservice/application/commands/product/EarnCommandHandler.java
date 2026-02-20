package com.gt.adloyaltypointsservice.application.commands.product;

import com.gt.adloyaltypointsservice.channels.web.request.EarnRequest;
import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;
import org.springframework.stereotype.Service;

@Service
public class EarnCommandHandler implements EarnCommand {

    @Override
    public EarnTransactionResponse earn(EarnRequest command) {
        return null;
    }
}
