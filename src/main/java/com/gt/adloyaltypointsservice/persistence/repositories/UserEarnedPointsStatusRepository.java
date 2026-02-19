package com.gt.adloyaltypointsservice.persistence.repositories;


import com.gt.adloyaltypointsservice.persistence.entities.UserEarnedPointsStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserEarnedPointsStatusRepository extends JpaRepository<UserEarnedPointsStatusEntity, Long> {

    /**
     * FIFO query: finds ACTIVE/PARTIALLY_REDEEMED earned points for a user, ordered oldest-first.
     * Uses pessimistic write lock (FOR UPDATE SKIP LOCKED) for concurrent burn safety.
     */
}
