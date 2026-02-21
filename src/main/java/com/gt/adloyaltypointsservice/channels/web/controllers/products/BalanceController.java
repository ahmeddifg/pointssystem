package com.gt.adloyaltypointsservice.channels.web.controllers.products;


import com.gt.adloyaltypointsservice.application.queries.product.Balance.BalanceQueryHandler;
import com.gt.adloyaltypointsservice.channels.web.response.BalanceResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/balance")
public class BalanceController {
    private BalanceQueryHandler balanceQueryHandler;

    public BalanceController(BalanceQueryHandler balanceQueryHandler) {
        this.balanceQueryHandler = balanceQueryHandler;
    }

    @GetMapping("/{userBusinessId}")
    public ResponseEntity<BalanceResponse> getByUserBusinessId(
            @PathVariable String userBusinessId) {
        var balanceDto = this.balanceQueryHandler.getUserBalanceByUserBusinessId(userBusinessId);
        return ResponseEntity.ok(new BalanceResponse(balanceDto.availableBalance()));
    }
}
