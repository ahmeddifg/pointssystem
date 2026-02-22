package com.gt.adloyaltypointsservice.shared;


import com.gt.adloyaltypointsservice.application.exceptions.DuplicateTransactionError;
import com.gt.adloyaltypointsservice.application.exceptions.InsufficientBalanceError;
import com.gt.adloyaltypointsservice.application.exceptions.PointsRuleNotActiveError;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import io.micrometer.tracing.Tracer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private final Tracer tracer;

    public GlobalExceptionHandler(Tracer tracer) {
        this.tracer = tracer;
    }

    @ExceptionHandler(ResourceNotFoundError.class)
    public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundError ex) {
        String traceId = resolveTraceId();
        log.warn("Resource not found: {} [traceId={}]", ex.getMessage(), traceId);
        ApiError error = new ApiError(ErrorCodes.NOT_FOUND, ex.getMessage(), traceId);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(PointsRuleNotActiveError.class)
    public ResponseEntity<ApiError> handleRuleNotActive(PointsRuleNotActiveError ex) {
        String traceId = resolveTraceId();
        log.warn("Points rule not active: {} [traceId={}]", ex.getMessage(), traceId);
        ApiError error = new ApiError(ErrorCodes.RULE_NOT_ACTIVE, ex.getMessage(), traceId);
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(InsufficientBalanceError.class)
    public ResponseEntity<ApiError> handleInsufficientBalance(InsufficientBalanceError ex) {
        String traceId = resolveTraceId();
        log.warn("Insufficient balance: {} [traceId={}]", ex.getMessage(), traceId);
        ApiError error = new ApiError(ErrorCodes.INSUFFICIENT_BALANCE, ex.getMessage(), traceId);
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(DuplicateTransactionError.class)
    public ResponseEntity<ApiError> handleInsufficientBalance(DuplicateTransactionError ex) {
        String traceId = resolveTraceId();
        log.warn("Duplicate transaction: {} [traceId={}]", ex.getMessage(), traceId);
        ApiError error = new ApiError(ErrorCodes.DUPLICATE_TRANSACTION, ex.getMessage(), traceId);
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        String traceId = resolveTraceId();
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(fe -> errors.put(fe.getField(), fe.getDefaultMessage()));
        log.warn("Validation failed: fields={} [traceId={}]", errors.keySet(), traceId);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(Exception ex) {
        String traceId = resolveTraceId();
        log.error("Unhandled exception [traceId={}]", traceId, ex);
        ApiError error = new ApiError(ErrorCodes.INTERNAL_ERROR, "An unexpected error occurred", traceId);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    private String resolveTraceId() {
        return tracer.currentSpan() != null ? tracer.currentSpan().context().traceId() : "";
    }
}
