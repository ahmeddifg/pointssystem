package com.gt.adloyaltypointsservice.application.queries.admin.userproductmapping;

import com.gt.adloyaltypointsservice.application.dto.UserProductMappingDto;

import java.util.List;

public interface UserProductMappingQuery {
    List<UserProductMappingDto> getAllUserProductMappings();

    UserProductMappingDto getUserProductMappingById(long id);

    List<UserProductMappingDto> getUserProductMappingsByUser(Long internalUserId);
    UserProductMappingDto findBySourceProductIdAndUserInternalId(Long sourceProductId,Long userInternalId);
}
