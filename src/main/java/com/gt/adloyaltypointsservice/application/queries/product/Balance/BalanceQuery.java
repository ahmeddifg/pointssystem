package com.gt.adloyaltypointsservice.application.queries.product.Balance;

import com.gt.adloyaltypointsservice.application.dto.BalanceDto;

public interface BalanceQuery {
    BalanceDto getUserBalanceByUserBusinessId(String userBusinessId);
}
