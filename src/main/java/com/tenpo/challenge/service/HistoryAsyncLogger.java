package com.tenpo.challenge.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tenpo.challenge.persistence.CallHistoryEntity;
import com.tenpo.challenge.persistence.CallHistoryRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class HistoryAsyncLogger {

    private final CallHistoryRepository repo;
    private final ObjectMapper objectMapper;

    public HistoryAsyncLogger(CallHistoryRepository repo, ObjectMapper objectMapper) {
        this.repo = repo;
        this.objectMapper = objectMapper;
    }

    @Async
    public void logSuccess(String endpoint, Map<String, Object> params, Object responseBody) {
        try {
            repo.save(new CallHistoryEntity(
                    Instant.now(),
                    endpoint,
                    objectMapper.writeValueAsString(params),
                    objectMapper.writeValueAsString(responseBody),
                    null
            ));
        } catch (Exception ignored) {
            
        }
    }

    @Async
    public void logError(String endpoint, Map<String, Object> params, Exception error) {
        try {
            repo.save(new CallHistoryEntity(
                    Instant.now(),
                    endpoint,
                    objectMapper.writeValueAsString(params),
                    null,
                    error.getClass().getSimpleName() + ": " + error.getMessage()
            ));
        } catch (Exception ignored) {}
    }
}