package com.gt.adloyaltypointsservice.persistence.repositories;

import com.gt.adloyaltypointsservice.persistence.entities.BurnEarnedMappingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BurnEarnedMappingRepository extends JpaRepository<BurnEarnedMappingEntity, Long> {
}
