package com.gt.adloyaltypointsservice.application.commands.transactions;

import com.gt.adloyaltypointsservice.application.dto.commanddto.EarnCommandDto;

public interface EarnCommand {
    void earnSubmitRequest(EarnCommandDto command);
    void earnProcessRequest(EarnCommandDto command);

}
