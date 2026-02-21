package com.gt.adloyaltypointsservice.shared;

public final class ErrorCodes {

    private ErrorCodes() {
    }

    public static final String VALIDATION_ERROR = "VALIDATION_ERROR";
    public static final String DUPLICATE_TRANSACTION = "DUPLICATE_TRANSACTION";
    public static final String INSUFFICIENT_POINTS = "INSUFFICIENT_POINTS";
    public static final String INSUFFICIENT_BALANCE = "INSUFFICIENT_BALANCE";
    public static final String RULE_NOT_APPLICABLE = "RULE_NOT_APPLICABLE";
    public static final String RULE_NOT_ACTIVE = "RULE_NOT_ACTIVE";
    public static final String NOT_FOUND = "NOT_FOUND";
    public static final String INTERNAL_ERROR = "INTERNAL_ERROR";
}
