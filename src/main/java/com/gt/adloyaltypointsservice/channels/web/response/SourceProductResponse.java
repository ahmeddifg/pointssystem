package com.gt.adloyaltypointsservice.channels.web.response;

import com.gt.adloyaltypointsservice.application.dto.SourceProductDto;

public record SourceProductResponse(Long sourceProductId, Long userBusinessId) {

    public static SourceProductResponse fromModel(SourceProductDto dto) {
        return new SourceProductResponse(dto.sourceProductId(), dto.userBusinessId());
    }
}
