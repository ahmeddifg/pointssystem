package com.gt.adloyaltypointsservice.application.queries.transactions.Balance;

import com.gt.adloyaltypointsservice.application.dto.BalanceDto;

public interface BalanceQuery {
    BalanceDto getUserBalanceByUserBusinessId(String userBusinessId);
}
