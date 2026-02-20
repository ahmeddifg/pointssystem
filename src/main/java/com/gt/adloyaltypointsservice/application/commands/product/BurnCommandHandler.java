package com.gt.adloyaltypointsservice.application.commands.product;

import com.gt.adloyaltypointsservice.channels.web.request.BurnRequest;
import com.gt.adloyaltypointsservice.channels.web.response.BurnResponse;
import org.springframework.stereotype.Service;

@Service
public class BurnCommandHandler implements BurnCommand {
    @Override
    public BurnResponse burn(BurnRequest command) {
        return null;
    }
}
