package com.gt.adloyaltypointsservice.application.queries.admin.transactionhistory;

import com.gt.adloyaltypointsservice.application.dto.querydto.TransactionHistoryDto;
import com.gt.adloyaltypointsservice.shared.TransactionType;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionHistoryQuery {
    Page<TransactionHistoryDto> listEarns(Pageable pageable);
    Page<TransactionHistoryDto> listEarnsByUser(Long internalUserId, Pageable pageable);
    Page<TransactionHistoryDto> listBurns(Pageable pageable);
    Page<TransactionHistoryDto> listBurnsByUser(Long internalUserId, Pageable pageable);

    boolean validateTransaction(@NotBlank(message = "productTrnRefId is required") String trnId, TransactionType transactionType);
}
