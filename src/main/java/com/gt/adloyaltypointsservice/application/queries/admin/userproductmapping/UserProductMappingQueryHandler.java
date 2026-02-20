package com.gt.adloyaltypointsservice.application.queries.admin.userproductmapping;

import com.gt.adloyaltypointsservice.application.dto.UserProductMappingDto;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import com.gt.adloyaltypointsservice.persistence.repositories.UserProductMappingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserProductMappingQueryHandler implements UserProductMappingQuery {

    private final UserProductMappingRepository userProductMappingRepository;

    public UserProductMappingQueryHandler(UserProductMappingRepository userProductMappingRepository) {
        this.userProductMappingRepository = userProductMappingRepository;
    }

    @Override
    public List<UserProductMappingDto> getAllUserProductMappings() {
        return this.userProductMappingRepository.findAll().stream()
                .map(UserProductMappingDto::mapFromEntity).toList();
    }

    @Override
    public UserProductMappingDto getUserProductMappingById(long id) {
        throw new ResourceNotFoundError("UserProductMapping", id);
    }

    @Override
    public List<UserProductMappingDto> getUserProductMappingsByUser(Long internalUserId) {
        return this.userProductMappingRepository.findByInternalUserId(internalUserId).stream()
                .map(UserProductMappingDto::mapFromEntity).toList();
    }

    @Override
    public UserProductMappingDto findBySourceProductIdAndUserInternalId(Long sourceProductId, Long userInternalId) {
        return UserProductMappingDto.mapFromEntity(this.userProductMappingRepository.
                findBySourceProductIdAndInternalUserId(sourceProductId, userInternalId).orElseThrow(() -> new ResourceNotFoundError("UserProductMapping", sourceProductId)));
    }
}
