package com.gt.adloyaltypointsservice.application.commands.transactions;

import com.gt.adloyaltypointsservice.application.dto.commanddto.BurnCommandDto;
import com.gt.adloyaltypointsservice.channels.product.response.BurnResponse;

public interface BurnCommand {
    BurnResponse burn(BurnCommandDto command);
}
