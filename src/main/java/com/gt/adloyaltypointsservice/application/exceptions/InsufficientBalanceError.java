package com.gt.adloyaltypointsservice.application.exceptions;

public class InsufficientBalanceError extends DomainError {

    private final int available;
    private final int required;

    public InsufficientBalanceError(int available, int required) {
        super("INSUFFICIENT_POINTS",
                "Insufficient points: available=" + available + ", required=" + required);
        this.available = available;
        this.required = required;
    }

    public int getAvailable() {
        return available;
    }

    public int getRequired() {
        return required;
    }
}
