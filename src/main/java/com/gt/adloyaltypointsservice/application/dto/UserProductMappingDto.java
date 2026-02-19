package com.gt.adloyaltypointsservice.application.dto;

import com.gt.adloyaltypointsservice.persistence.entities.UserProductMappingEntity;

public record UserProductMappingDto(
        Long internalUserId,
        Long sourceProductId,
        String userProductExternalId
) {

    public static UserProductMappingDto mapFromEntity(UserProductMappingEntity userProductMappingEntity) {
        return new UserProductMappingDto(
                userProductMappingEntity.getInternalUserId(),
                userProductMappingEntity.getSourceProductId(),
                userProductMappingEntity.getUserProductExternalId()
        );
    }
}