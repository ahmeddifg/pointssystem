package com.gt.adloyaltypointsservice.application.dto;

import com.gt.adloyaltypointsservice.persistence.entities.SourceProductEntity;

public record SourceProductDto(Long sourceProductId, Long userBusinessId) {

    public static SourceProductDto mapFromEntity(SourceProductEntity sourceProductEntity) {
        return new SourceProductDto(
                sourceProductEntity.getSourceProductId(),
                sourceProductEntity.getUserBusinessId()
        );
    }
}