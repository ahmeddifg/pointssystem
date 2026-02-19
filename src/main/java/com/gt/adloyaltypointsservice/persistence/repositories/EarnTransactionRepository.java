package com.gt.adloyaltypointsservice.persistence.repositories;

import com.gt.adloyaltypointsservice.persistence.entities.EarnTransactionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EarnTransactionRepository extends JpaRepository<EarnTransactionEntity, Long> {

    Page<EarnTransactionEntity> findByUserInternalId(Long userInternalId, Pageable pageable);

}
