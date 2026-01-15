package com.tenpo.challenge.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CalculationService {

    private final PercentageCacheService percentageCacheService;

    public CalculationService(PercentageCacheService percentageCacheService) {
        this.percentageCacheService = percentageCacheService;
    }

    public BigDecimal calculate(BigDecimal num1, BigDecimal num2) {
        BigDecimal sum = num1.add(num2);
        BigDecimal percent = percentageCacheService.getPercentageWithCacheFallback();
        BigDecimal multiplier = percent.divide(new BigDecimal("100"), 10, RoundingMode.HALF_UP);
        BigDecimal extra = sum.multiply(multiplier);
        return sum.add(extra).setScale(2, RoundingMode.HALF_UP);
    }
}
