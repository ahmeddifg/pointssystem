package com.gt.adloyaltypointsservice.channels.web.response;

import com.gt.adloyaltypointsservice.application.dto.UserProductMappingDto;

public record UserProductMappingResponse(Long internalUserId, Long sourceProductId, String userProductExternalId) {

    public static UserProductMappingResponse fromModel(UserProductMappingDto dto) {
        return new UserProductMappingResponse(dto.internalUserId(), dto.sourceProductId(), dto.userProductExternalId());
    }
}
