package com.gt.adloyaltypointsservice.application.exceptions;

public class PointsRuleNotActiveError extends DomainError {

    public PointsRuleNotActiveError(String resource, Object identifier) {
        super("Pints Rule Not Active", resource + " Rule Id " + identifier);
    }
}
