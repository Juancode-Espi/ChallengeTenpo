package com.tenpo.challenge.persistence;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "call_history")
public class CallHistoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private String endpoint;

    @Column(columnDefinition = "text")
    private String parametersJson;

    @Column(columnDefinition = "text")
    private String responseJson;

    @Column(columnDefinition = "text")
    private String error;

    protected CallHistoryEntity() {}

    public CallHistoryEntity(Instant createdAt, String endpoint, String parametersJson,
                             String responseJson, String error) {
        this.createdAt = createdAt;
        this.endpoint = endpoint;
        this.parametersJson = parametersJson;
        this.responseJson = responseJson;
        this.error = error;
    }

    public Long getId() {
        return id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public String getParametersJson() {
        return parametersJson;
    }

    public String getResponseJson() {
        return responseJson;
    }

    public String getError() {
        return error;
    }
}
