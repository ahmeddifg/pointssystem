package com.gt.adloyaltypointsservice.application.commands.product;

import com.gt.adloyaltypointsservice.channels.product.request.BurnRequest;
import com.gt.adloyaltypointsservice.channels.product.response.BurnResponse;

public interface BurnCommand {
    BurnResponse burn(BurnRequest command);
}
