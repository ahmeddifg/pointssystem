package com.gt.adloyaltypointsservice.persistence.repositories;


import com.gt.adloyaltypointsservice.persistence.entities.UserEarnedPointsStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserEarnedPointsStatusRepository extends JpaRepository<UserEarnedPointsStatusEntity, Long> {



    @Query(value = """
            SELECT eps.* FROM loyalty.user_earned_points_status eps
            JOIN loyalty.earn_transaction et ON et.earn_trn_id = eps.earn_trn_id
            WHERE et.user_internal_id = :userId
              AND eps.points_status IN ('ACTIVE', 'PARTIALLY_REDEEMED')
              AND eps.points_earned_final > 0
              AND eps.expire_at>now()
            ORDER BY eps.earned_at ASC
            FOR UPDATE NOWAIT
            """, nativeQuery = true)
    List<UserEarnedPointsStatusEntity> findActiveByUserForUpdate(@Param("userId") Long userId);

    @Query(value = """
            SELECT sum(eps.points_earned_final) FROM loyalty.user_earned_points_status eps
            JOIN loyalty.earn_transaction et ON et.earn_trn_id = eps.earn_trn_id
            WHERE et.user_internal_id = :userId
              AND eps.points_status IN ('ACTIVE', 'PARTIALLY_REDEEMED')
              AND eps.points_earned_final > 0
              AND eps.expire_at>now()
            """, nativeQuery = true)
    Integer getSumActivePointsForUser(@Param("userId") Long userId);

}
