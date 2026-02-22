package com.gt.adloyaltypointsservice.application.exceptions;

public class DuplicateTransactionError extends DomainError {

    public DuplicateTransactionError( Object identifier) {
        super("Duplicate Transaction Error",  " Transaction ID already exists: " + identifier);
    }
}
