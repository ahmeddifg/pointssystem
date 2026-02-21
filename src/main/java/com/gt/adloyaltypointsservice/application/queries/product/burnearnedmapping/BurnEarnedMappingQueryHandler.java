package com.gt.adloyaltypointsservice.application.queries.product.burnearnedmapping;

import com.gt.adloyaltypointsservice.persistence.repositories.BurnEarnedMappingRepository;
import org.springframework.stereotype.Service;

@Service
public class BurnEarnedMappingQueryHandler implements BurnEarnedMappingQuery {
    private final BurnEarnedMappingRepository burnEarnedMappingRepository;

    public BurnEarnedMappingQueryHandler(BurnEarnedMappingRepository burnEarnedMappingRepository){
        this.burnEarnedMappingRepository = burnEarnedMappingRepository;
    }
}
