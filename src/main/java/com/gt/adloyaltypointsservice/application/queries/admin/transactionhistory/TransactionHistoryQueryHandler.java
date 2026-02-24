package com.gt.adloyaltypointsservice.application.queries.admin.transactionhistory;

import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;
import com.gt.adloyaltypointsservice.persistence.repositories.BurnTransactionRepository;
import com.gt.adloyaltypointsservice.persistence.repositories.EarnTransactionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TransactionHistoryQueryHandler implements TransactionHistoryQuery {

    private final EarnTransactionRepository earnTransactionRepository;
    private final BurnTransactionRepository burnTransactionRepository;

    public TransactionHistoryQueryHandler(EarnTransactionRepository earnTransactionRepository,
                                          BurnTransactionRepository burnTransactionRepository) {
        this.earnTransactionRepository = earnTransactionRepository;
        this.burnTransactionRepository = burnTransactionRepository;
    }

    @Override
    public Page<EarnTransactionResponse> listEarns(Pageable pageable) {
        return this.earnTransactionRepository.findAll(pageable)
                .map(EarnTransactionResponse::fromEarnEntity);
    }

    @Override
    public Page<EarnTransactionResponse> listEarnsByUser(Long internalUserId, Pageable pageable) {
        return this.earnTransactionRepository.findByUserInternalId(internalUserId, pageable)
                .map(EarnTransactionResponse::fromEarnEntity);
    }

    @Override
    public Page<EarnTransactionResponse> listBurns(Pageable pageable) {
        return this.burnTransactionRepository.findAll(pageable)
                .map(EarnTransactionResponse::fromBurnEntity);
    }

    @Override
    public Page<EarnTransactionResponse> listBurnsByUser(Long internalUserId, Pageable pageable) {
        return this.burnTransactionRepository.findByUserInternalId(internalUserId, pageable)
                .map(EarnTransactionResponse::fromBurnEntity);
    }

    @Override
    public boolean validateTransaction(String s) {
        if(this.burnTransactionRepository.findByProductTrnRefId(s).size()>0){
            return false;
        }else if(this.earnTransactionRepository.findByProductTrnRefId(s).size()>0){
            return false;
        }
        else return true;
    }
}
