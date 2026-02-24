package com.gt.adloyaltypointsservice.application.dto.commanddto;

public record CreateUserProductMappingCommandDto(
        Long internalUserId,
        Long sourceProductId,
        String userProductExternalId
) {
}
