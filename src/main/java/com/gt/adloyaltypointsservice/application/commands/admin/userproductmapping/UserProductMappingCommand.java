package com.gt.adloyaltypointsservice.application.commands.admin.userproductmapping;

import com.gt.adloyaltypointsservice.application.dto.UserProductMappingDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateUserProductMappingCommandDto;

public interface UserProductMappingCommand {
    UserProductMappingDto createUserProductMapping(CreateUserProductMappingCommandDto command);

    void deleteUserProductMapping(Long internalUserId, Long sourceProductId);
}
