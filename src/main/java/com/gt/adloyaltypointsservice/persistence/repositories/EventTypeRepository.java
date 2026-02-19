package com.gt.adloyaltypointsservice.persistence.repositories;

import com.gt.adloyaltypointsservice.persistence.entities.EventTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventTypeRepository extends JpaRepository<com.gt.adloyaltypointsservice.persistence.entities.EventTypeEntity, Long> {

    List<EventTypeEntity> findBySourceProductId(Long sourceProductId);
}
