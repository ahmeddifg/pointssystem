package com.gt.adloyaltypointsservice.persistence.repositories;

import com.gt.adloyaltypointsservice.persistence.entities.EventSizeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventSizeRepository extends JpaRepository<EventSizeEntity, Long> {

    Optional<com.gt.adloyaltypointsservice.persistence.entities.EventSizeEntity> findByEventSizeName(String eventSizeName);
}
