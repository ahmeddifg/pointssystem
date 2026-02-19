package com.gt.adloyaltypointsservice.persistence.repositories;

import com.gt.adloyaltypointsservice.persistence.entities.BurnTransactionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BurnTransactionRepository extends JpaRepository<BurnTransactionEntity, Long> {

    Page<BurnTransactionEntity> findByUserInternalId(Long userInternalId, Pageable pageable);
}
