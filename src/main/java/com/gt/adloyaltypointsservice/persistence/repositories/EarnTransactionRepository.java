package com.gt.adloyaltypointsservice.persistence.repositories;

import com.gt.adloyaltypointsservice.persistence.entities.EarnTransactionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface EarnTransactionRepository extends JpaRepository<EarnTransactionEntity, Long> {

    Page<EarnTransactionEntity> findByUserInternalId(Long userInternalId, Pageable pageable);

    List<EarnTransactionEntity> findByProductTrnRefId(String s);
}
