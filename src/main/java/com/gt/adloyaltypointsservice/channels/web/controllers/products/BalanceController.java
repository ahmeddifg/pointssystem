package com.gt.adloyaltypointsservice.channels.web.controllers.products;


import com.gt.adloyaltypointsservice.channels.web.response.BalanceResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/balance")
public class BalanceController {


    public BalanceController() {
    }

    @GetMapping("/{userBusinessId}")
    public ResponseEntity<BalanceResponse> getByUserBusinessId(
            @PathVariable Long userBusinessId) {
        return null;
    }

    @GetMapping("/external/{externalUserId}")
    public ResponseEntity<BalanceResponse> getByExternalUserId(
            @PathVariable String externalUserId,
            @RequestParam Long sourceProductId) {
        return null;
    }
}
