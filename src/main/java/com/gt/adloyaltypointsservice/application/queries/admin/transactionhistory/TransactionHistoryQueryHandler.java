package com.gt.adloyaltypointsservice.application.queries.admin.transactionhistory;

import com.gt.adloyaltypointsservice.application.dto.querydto.TransactionHistoryDto;
import com.gt.adloyaltypointsservice.persistence.repositories.BurnTransactionRepository;
import com.gt.adloyaltypointsservice.persistence.repositories.EarnTransactionRepository;
import com.gt.adloyaltypointsservice.shared.TransactionType;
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
    public Page<TransactionHistoryDto> listEarns(Pageable pageable) {
        return this.earnTransactionRepository.findAll(pageable)
                .map(TransactionHistoryDto::fromEarnEntity);
    }

    @Override
    public Page<TransactionHistoryDto> listEarnsByUser(Long internalUserId, Pageable pageable) {
        return this.earnTransactionRepository.findByUserInternalId(internalUserId, pageable)
                .map(TransactionHistoryDto::fromEarnEntity);
    }

    @Override
    public Page<TransactionHistoryDto> listBurns(Pageable pageable) {
        return this.burnTransactionRepository.findAll(pageable)
                .map(TransactionHistoryDto::fromBurnEntity);
    }

    @Override
    public Page<TransactionHistoryDto> listBurnsByUser(Long internalUserId, Pageable pageable) {
        return this.burnTransactionRepository.findByUserInternalId(internalUserId, pageable)
                .map(TransactionHistoryDto::fromBurnEntity);
    }

    @Override
    public boolean validateTransaction(String trnId, TransactionType transactionType) {
        if(transactionType.equals(TransactionType.BURN)){
            return !(this.burnTransactionRepository.findByProductTrnRefId(trnId).size()>0);
        }else if(transactionType.equals(TransactionType.EARN)){
            return !(this.earnTransactionRepository.findByProductTrnRefId(trnId).size()>0);
        }
        else return true;
    }
}
