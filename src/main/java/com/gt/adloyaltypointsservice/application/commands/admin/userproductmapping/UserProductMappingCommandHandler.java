package com.gt.adloyaltypointsservice.application.commands.admin.userproductmapping;

import com.gt.adloyaltypointsservice.application.dto.UserProductMappingDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateUserProductMappingCommandDto;
import com.gt.adloyaltypointsservice.persistence.repositories.UserProductMappingRepository;
import org.springframework.stereotype.Service;

@Service
public class UserProductMappingCommandHandler implements UserProductMappingCommand {
    
    private final UserProductMappingRepository userProductMappingRepository;
    
    public UserProductMappingCommandHandler(UserProductMappingRepository userProductMappingRepository) {
        this.userProductMappingRepository = userProductMappingRepository;
    }
    
    @Override
    public UserProductMappingDto createUserProductMapping(CreateUserProductMappingCommandDto request) {
        com.gt.adloyaltypointsservice.persistence.entities.UserProductMappingEntity entity = new com.gt.adloyaltypointsservice.persistence.entities.UserProductMappingEntity();
        entity.setInternalUserId(request.internalUserId());
        entity.setSourceProductId(request.sourceProductId());
        entity.setUserProductExternalId(request.userProductExternalId());
        return UserProductMappingDto.mapFromEntity(this.userProductMappingRepository.save(entity));
    }

    @Override
    public void deleteUserProductMapping(Long internalUserId, Long sourceProductId) {
        userProductMappingRepository.deleteByInternalUserIdAndSourceProductId(internalUserId, sourceProductId);
    }
}
