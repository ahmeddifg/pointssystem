package com.gt.adloyaltypointsservice.application.exceptions;

public class ResourceNotFoundError extends DomainError {

    public ResourceNotFoundError(String resource, Object identifier) {
        super("NOT_FOUND", resource + " not found: " + identifier);
    }
}
