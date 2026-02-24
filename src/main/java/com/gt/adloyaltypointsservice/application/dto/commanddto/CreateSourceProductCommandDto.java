package com.gt.adloyaltypointsservice.application.dto.commanddto;

public record CreateSourceProductCommandDto(
        Long sourceProductId,
        String productName
) {
}
