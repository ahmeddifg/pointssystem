package com.gt.adloyaltypointsservice.persistence.repositories;

import com.gt.adloyaltypointsservice.persistence.entities.UserCurrentPointsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserCurrentPointsRepository extends JpaRepository<UserCurrentPointsEntity, Long> {

    Optional<UserCurrentPointsEntity> findByInternalUserId(Long internalUserId);
}
