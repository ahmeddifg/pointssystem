package com.gt.adloyaltypointsservice.persistence.repositories;

import com.gt.adloyaltypointsservice.persistence.entities.EventPointRuleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EventPointRuleRepository extends JpaRepository<EventPointRuleEntity, Long> {

    Optional<EventPointRuleEntity> findBySourceProductIdAndEventTypeIdAndEventSizeId(
            Long sourceProductId, Long eventTypeId, Long eventSizeId);

    List<EventPointRuleEntity> findBySourceProductId(Long sourceProductId);
}
