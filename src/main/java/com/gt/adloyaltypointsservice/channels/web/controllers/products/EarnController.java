package com.gt.adloyaltypointsservice.channels.web.controllers.products;


import com.gt.adloyaltypointsservice.channels.web.request.EarnRequest;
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
    public EarnController() {
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> earn(@Valid @RequestBody EarnRequest command) {
        return null;
    }
}
