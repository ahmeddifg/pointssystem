package com.gt.adloyaltypointsservice.channels.product;


import com.gt.adloyaltypointsservice.application.commands.transactions.EarnCommand;
import com.gt.adloyaltypointsservice.application.dto.commanddto.EarnCommandDto;
import com.gt.adloyaltypointsservice.channels.product.request.EarnRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/earn")
public class EarnController {

    private final EarnCommand earnCommand;

    public EarnController(EarnCommand earnCommand) {
        this.earnCommand= earnCommand;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> earn(@Valid @RequestBody EarnRequest command) {
        EarnCommandDto dto = new EarnCommandDto(
                command.sourceProductId(), command.eventTypeId(), command.eventSizeId(),
                command.userBusinessId(), command.productTrnRefId());
        this.earnCommand.earnSubmitRequest(dto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
