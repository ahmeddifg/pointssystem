package com.gt.adloyaltypointsservice.application.queries.transactions.burnearnedmapping;

import com.gt.adloyaltypointsservice.persistence.repositories.BurnEarnedMappingRepository;
import org.springframework.stereotype.Service;

@Service
public class BurnEarnedMappingQueryHandler implements BurnEarnedMappingQuery {
    private final BurnEarnedMappingRepository burnEarnedMappingRepository;

    public BurnEarnedMappingQueryHandler(BurnEarnedMappingRepository burnEarnedMappingRepository){
        this.burnEarnedMappingRepository = burnEarnedMappingRepository;
    }
}
