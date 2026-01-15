package com.tenpo.challenge.service;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CalculationServiceTest {

    @Test
    void calculate_applies_percentage() {
        PercentageCacheService cache = Mockito.mock(PercentageCacheService.class);
        Mockito.when(cache.getPercentageWithCacheFallback()).thenReturn(new BigDecimal("20"));

        CalculationService service = new CalculationService(cache);

        BigDecimal result = service.calculate(new BigDecimal("10"), new BigDecimal("5"));
        // sum=15, 20% => 3, total=18.00
        assertEquals(new BigDecimal("18.00"), result);
    }
}