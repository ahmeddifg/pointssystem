package com.gt.adloyaltypointsservice.application.dto.commanddto;

public record BurnCommandDto(
        Long sourceProductId,
        Long eventTypeId,
        Long eventSizeId,
        String userBusinessId,
        String productTrnRefId
) {
}
