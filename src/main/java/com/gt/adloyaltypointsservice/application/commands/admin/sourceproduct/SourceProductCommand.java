package com.gt.adloyaltypointsservice.application.commands.admin.sourceproduct;

import com.gt.adloyaltypointsservice.application.dto.SourceProductDto;
import com.gt.adloyaltypointsservice.channels.web.request.CreateSourceProductRequest;

public interface SourceProductCommand {
    SourceProductDto createSourceProduct(CreateSourceProductRequest createSourceProductRequest);

    SourceProductDto updateSourceProduct(long id, CreateSourceProductRequest createSourceProductRequest);

    void deleteSourceProduct(long id);
}
