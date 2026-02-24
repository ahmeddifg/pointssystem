package com.gt.adloyaltypointsservice.channels.web.controllers.admin;

import com.gt.adloyaltypointsservice.application.dto.querydto.TransactionHistoryDto;
import com.gt.adloyaltypointsservice.application.queries.admin.transactionhistory.TransactionHistoryQuery;
import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/v1/transactions")
public class TransactionHistoryAdminController {
    private TransactionHistoryQuery transactionHistoryQuery;

    public TransactionHistoryAdminController(TransactionHistoryQuery transactionHistoryQuery) {
        this.transactionHistoryQuery = transactionHistoryQuery;
    }

    @GetMapping("/earn")
    public Page<EarnTransactionResponse> listEarns(Pageable pageable) {
        return this.transactionHistoryQuery.listEarns(pageable)
                .map(dto -> new EarnTransactionResponse(dto.transactionId(), dto.userInternalId(), dto.ruleId(),
                        dto.eventSizeId(), dto.eventTypeId(), dto.sourceProductId(),
                        dto.points(), dto.productTrnRefId(), dto.createdAt()));
    }

    @GetMapping("/earn/user/{internalUserId}")
    public Page<EarnTransactionResponse> listEarnsByUser(@PathVariable Long internalUserId,
                                                         Pageable pageable) {
        return this.transactionHistoryQuery.listEarnsByUser(internalUserId, pageable)
                .map(dto -> new EarnTransactionResponse(dto.transactionId(), dto.userInternalId(), dto.ruleId(),
                        dto.eventSizeId(), dto.eventTypeId(), dto.sourceProductId(),
                        dto.points(), dto.productTrnRefId(), dto.createdAt()));
    }

    @GetMapping("/burn")
    public Page<EarnTransactionResponse> listBurns(Pageable pageable) {
        return this.transactionHistoryQuery.listBurns(pageable)
                .map(dto -> new EarnTransactionResponse(dto.transactionId(), dto.userInternalId(), dto.ruleId(),
                        dto.eventSizeId(), dto.eventTypeId(), dto.sourceProductId(),
                        dto.points(), dto.productTrnRefId(), dto.createdAt()));
    }

    @GetMapping("/burn/user/{internalUserId}")
    public Page<EarnTransactionResponse> listBurnsByUser(@PathVariable Long internalUserId,
                                                         Pageable pageable) {
        return this.transactionHistoryQuery.listBurnsByUser(internalUserId, pageable)
                .map(dto -> new EarnTransactionResponse(dto.transactionId(), dto.userInternalId(), dto.ruleId(),
                        dto.eventSizeId(), dto.eventTypeId(), dto.sourceProductId(),
                        dto.points(), dto.productTrnRefId(), dto.createdAt()));
    }
}
