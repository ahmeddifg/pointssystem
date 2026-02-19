package com.gt.adloyaltypointsservice.persistence.repositories;

import com.gt.adloyaltypointsservice.persistence.entities.BurnEarnedOutboxEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BurnEarnedOutboxRepository extends JpaRepository<BurnEarnedOutboxEntity, Long> {
}
