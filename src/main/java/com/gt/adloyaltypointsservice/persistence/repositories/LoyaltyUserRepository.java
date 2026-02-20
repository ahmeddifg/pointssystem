package com.gt.adloyaltypointsservice.persistence.repositories;

import com.gt.adloyaltypointsservice.persistence.entities.LoyaltyUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LoyaltyUserRepository extends JpaRepository<LoyaltyUserEntity, Long> {

    Optional<LoyaltyUserEntity> findByUserBusinessId(String userBusinessId);
}
