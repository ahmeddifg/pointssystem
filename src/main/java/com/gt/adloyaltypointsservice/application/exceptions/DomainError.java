package com.gt.adloyaltypointsservice.application.exceptions;

public abstract class DomainError extends RuntimeException {

    private final String errorCode;

    protected DomainError(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
