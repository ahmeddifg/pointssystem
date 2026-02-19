package com.gt.adloyaltypointsservice.application.queries.admin.transactionhistory;

import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionHistoryQuery {
    Page<EarnTransactionResponse> listEarns(Pageable pageable);
    Page<EarnTransactionResponse> listEarnsByUser(Long internalUserId, Pageable pageable);
    Page<EarnTransactionResponse> listBurns(Pageable pageable);
    Page<EarnTransactionResponse> listBurnsByUser(Long internalUserId, Pageable pageable);
}
