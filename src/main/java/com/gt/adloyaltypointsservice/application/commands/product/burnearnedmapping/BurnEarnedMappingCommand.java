package com.gt.adloyaltypointsservice.application.commands.product.burnearnedmapping;

public interface BurnEarnedMappingCommand {

    void saveBurnEarnedMapping(Long earnPointsId, Long burnTrnId, int pointsDeducted);
}
