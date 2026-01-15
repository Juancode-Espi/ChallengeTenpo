package com.tenpo.challenge.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(name = "CalculationResponse", description = "Respuesta del cálculo")
public record CalculationResponse(BigDecimal result) {
}
