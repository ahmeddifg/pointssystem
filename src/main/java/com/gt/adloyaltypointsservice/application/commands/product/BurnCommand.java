package com.gt.adloyaltypointsservice.application.commands.product;

import com.gt.adloyaltypointsservice.channels.web.request.BurnRequest;
import com.gt.adloyaltypointsservice.channels.web.response.BurnResponse;

public interface BurnCommand {
    BurnResponse burn(BurnRequest command);
}
