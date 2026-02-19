package com.gt.adloyaltypointsservice.persistence.repositories;

import com.gt.adloyaltypointsservice.persistence.entities.SourceProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SourceProductRepository extends JpaRepository<SourceProductEntity, Long> {
}
