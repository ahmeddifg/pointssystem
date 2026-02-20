package com.gt.adloyaltypointsservice.application.commands.admin.userproductmapping;

import com.gt.adloyaltypointsservice.application.dto.UserProductMappingDto;
import com.gt.adloyaltypointsservice.channels.web.request.CreateUserProductMappingRequest;

public interface UserProductMappingCommand {
    UserProductMappingDto createUserProductMapping(CreateUserProductMappingRequest request);

    void deleteUserProductMapping(Long internalUserId, Long sourceProductId);
}
