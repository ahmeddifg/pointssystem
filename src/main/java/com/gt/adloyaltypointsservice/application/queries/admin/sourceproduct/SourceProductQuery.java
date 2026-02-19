package com.gt.adloyaltypointsservice.application.queries.admin.sourceproduct;

import com.gt.adloyaltypointsservice.application.dto.SourceProductDto;

import java.util.List;

public interface SourceProductQuery {
    List<SourceProductDto> getAllSourceProducts();

    SourceProductDto getSourceProductById(long id);
}
