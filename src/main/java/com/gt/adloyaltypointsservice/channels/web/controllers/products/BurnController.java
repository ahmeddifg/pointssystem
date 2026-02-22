package com.gt.adloyaltypointsservice.channels.web.controllers.products;

import com.gt.adloyaltypointsservice.application.commands.product.BurnCommand;
import com.gt.adloyaltypointsservice.channels.web.request.BurnRequest;
import com.gt.adloyaltypointsservice.channels.web.response.BurnResponse;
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
        return  ResponseEntity.ok(this.burnCommand.burn(command));
    }
}
