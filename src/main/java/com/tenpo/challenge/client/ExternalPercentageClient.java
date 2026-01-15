package com.tenpo.challenge.client;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

@Component
public class ExternalPercentageClient {

    // Mock
    public BigDecimal fetchPercentage() {
        boolean fail = ThreadLocalRandom.current().nextInt(10) == 0; // 10%
        if (fail) throw new RuntimeException("External service failed");
        return new BigDecimal("20"); // 20 (%)
    }
}