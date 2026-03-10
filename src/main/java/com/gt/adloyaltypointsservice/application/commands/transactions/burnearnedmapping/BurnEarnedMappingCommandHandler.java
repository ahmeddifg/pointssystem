package com.gt.adloyaltypointsservice.application.commands.transactions.burnearnedmapping;

import com.gt.adloyaltypointsservice.persistence.entities.BurnEarnedMappingEntity;
import com.gt.adloyaltypointsservice.persistence.repositories.BurnEarnedMappingRepository;
import org.springframework.stereotype.Service;

@Service
public class BurnEarnedMappingCommandHandler implements BurnEarnedMappingCommand {
    private final BurnEarnedMappingRepository burnEarnedMappingRepository;

    public BurnEarnedMappingCommandHandler(BurnEarnedMappingRepository burnEarnedMappingRepository){
        this.burnEarnedMappingRepository = burnEarnedMappingRepository;
    }

    @Override
    public void saveBurnEarnedMapping(Long earnPointsId, Long burnTrnId, int pointsDeducted) {
        BurnEarnedMappingEntity mapping = new BurnEarnedMappingEntity();
        mapping.setEarnPointsId(earnPointsId);
        mapping.setBurnTrnId(burnTrnId);
        mapping.setPointsDeducted(pointsDeducted);
        burnEarnedMappingRepository.save(mapping);
    }
}
