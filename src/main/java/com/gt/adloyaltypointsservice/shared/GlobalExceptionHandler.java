package com.gt.adloyaltypointsservice.shared;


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
    private final Tracer tracer;

    public GlobalExceptionHandler(Tracer tracer) {
        this.tracer = tracer;
    }
    @ExceptionHandler(ResourceNotFoundError.class)
    public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundError ex) {
        ApiError error = new ApiError(
                ErrorCodes.NOT_FOUND,
                ex.getMessage(),
                tracer.currentSpan()!=null?tracer.currentSpan().context().traceId():""
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
