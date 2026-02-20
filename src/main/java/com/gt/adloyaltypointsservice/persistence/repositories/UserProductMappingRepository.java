package com.gt.adloyaltypointsservice.persistence.repositories;

import aj.org.objectweb.asm.commons.Remapper;
import com.gt.adloyaltypointsservice.persistence.entities.UserProductMappingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserProductMappingRepository extends JpaRepository<UserProductMappingEntity, UserProductMappingEntity.UserProductMappingId> {

    boolean existsByInternalUserIdAndSourceProductId(Long internalUserId, Long sourceProductId);

    List<UserProductMappingEntity> findByInternalUserId(Long internalUserId);

    void deleteByInternalUserIdAndSourceProductId(Long internalUserId, Long sourceProductId);


    Optional<UserProductMappingEntity> findBySourceProductIdAndInternalUserId(Long sourceProductId, Long userInternalId);
}
