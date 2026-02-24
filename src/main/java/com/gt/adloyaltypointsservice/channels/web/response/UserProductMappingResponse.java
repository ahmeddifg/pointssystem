package com.gt.adloyaltypointsservice.channels.web.response;

public record UserProductMappingResponse(Long internalUserId, Long sourceProductId, String userProductExternalId) {
}
