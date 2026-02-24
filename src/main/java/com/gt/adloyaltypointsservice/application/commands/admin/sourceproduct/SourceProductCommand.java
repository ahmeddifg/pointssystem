package com.gt.adloyaltypointsservice.application.commands.admin.sourceproduct;

import com.gt.adloyaltypointsservice.application.dto.SourceProductDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateSourceProductCommandDto;

public interface SourceProductCommand {
    SourceProductDto createSourceProduct(CreateSourceProductCommandDto command);

    SourceProductDto updateSourceProduct(long id, CreateSourceProductCommandDto command);

    void deleteSourceProduct(long id);
}
