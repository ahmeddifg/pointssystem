package com.gt.adloyaltypointsservice.channels.web.response;

import com.gt.adloyaltypointsservice.application.dto.SourceProductDto;

public record SourceProductResponse(Long sourceProductId, String productName) {

    public static SourceProductResponse fromModel(SourceProductDto dto) {
        return new SourceProductResponse(dto.sourceProductId(), dto.productName());
    }
}
