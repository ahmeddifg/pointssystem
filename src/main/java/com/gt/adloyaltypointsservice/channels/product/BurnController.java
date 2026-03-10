package com.gt.adloyaltypointsservice.channels.product;

import com.gt.adloyaltypointsservice.application.commands.transactions.BurnCommand;
import com.gt.adloyaltypointsservice.application.dto.commanddto.BurnCommandDto;
import com.gt.adloyaltypointsservice.channels.product.request.BurnRequest;
import com.gt.adloyaltypointsservice.channels.product.response.BurnResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/burn")
public class BurnController {
    private final BurnCommand burnCommand;

    public BurnController(BurnCommand burnCommand) {
        this.burnCommand = burnCommand;
    }

    @PostMapping
    public ResponseEntity<BurnResponse> burn(@Valid @RequestBody BurnRequest command) {
        BurnCommandDto dto = new BurnCommandDto(
                command.sourceProductId(), command.eventTypeId(), command.eventSizeId(),
                command.userBusinessId(), command.productTrnRefId());
        return ResponseEntity.ok(this.burnCommand.burn(dto));
    }
}
