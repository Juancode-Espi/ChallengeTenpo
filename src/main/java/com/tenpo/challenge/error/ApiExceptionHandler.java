package com.tenpo.challenge.error;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(NoCachedPercentageException.class)
    public ResponseEntity<Map<String, Object>> handleNoCache(NoCachedPercentageException ex) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of(
                "timestamp", Instant.now().toString(),
                "error", "PERCENTAGE_UNAVAILABLE",
                "message", ex.getMessage()
        ));
    }
}
