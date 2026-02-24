package com.gt.adloyaltypointsservice.persistence.repositories;

import com.gt.adloyaltypointsservice.persistence.entities.BurnTransactionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface BurnTransactionRepository extends JpaRepository<BurnTransactionEntity, Long> {

    Page<BurnTransactionEntity> findByUserInternalId(Long userInternalId, Pageable pageable);

    List<BurnTransactionEntity> findByProductTrnRefId(String s);
}
