package com.gt.adloyaltypointsservice.application.queries.product.Balance;

import com.gt.adloyaltypointsservice.application.dto.BalanceDto;
import org.springframework.stereotype.Service;

@Service
public class BalanceQueryHandler implements BalanceQuery {
    @Override
    public BalanceDto getByUserBusinessId(Long userBusinessId) {
        return null;
    }

    @Override
    public BalanceDto getByExternalUserId(String externalUserId, Long sourceProductId) {
        return null;
    }
}
