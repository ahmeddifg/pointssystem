package com.gt.adloyaltypointsservice.application.commands.transactions.burnearnedmapping;

public interface BurnEarnedMappingCommand {

    void saveBurnEarnedMapping(Long earnPointsId, Long burnTrnId, int pointsDeducted);
}
