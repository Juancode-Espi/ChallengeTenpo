package com.tenpo.challenge.controller;

import com.tenpo.challenge.dto.CalculationResponse;
import com.tenpo.challenge.service.CalculationService;
import com.tenpo.challenge.service.HistoryAsyncLogger;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@Validated
@RestController
@RequestMapping("/api")
@Tag(name = "Calculation", description = "Operaciones de cálculo con porcentaje dinámico")
public class CalculationController {

    private final CalculationService calculationService;
    private final HistoryAsyncLogger logger;

    public CalculationController(CalculationService calculationService, HistoryAsyncLogger logger) {
        this.calculationService = calculationService;
        this.logger = logger;
    }

    @Operation(
            summary = "Calcula (num1 + num2) aplicando un porcentaje dinámico",
            description =
                    "Obtiene el porcentaje desde un servicio externo (mock), lo cachea por 30 minutos y aplica:\n"
                            + "result = (num1 + num2) + (num1 + num2) * porcentaje/100.\n"
                            + "Si el servicio externo falla, usa el último porcentaje cacheado; si no hay caché, retorna 503.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Cálculo exitoso",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = CalculationResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Parámetros inválidos"),
                    @ApiResponse(responseCode = "503", description = "Porcentaje no disponible y sin valor en caché",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(example = """
                      {
                        "timestamp": "2026-01-14T18:30:00Z",
                        "error": "PERCENTAGE_UNAVAILABLE",
                        "message": "External percentage unavailable and no cached value present"
                      }
                      """)))
            }
    )
    @GetMapping("/calculate")
    public CalculationResponse calculate(
            @Parameter(description = "Primer número", example = "10", required = true)
            @RequestParam @NotNull BigDecimal num1,

            @Parameter(description = "Segundo número", example = "5", required = true)
            @RequestParam @NotNull BigDecimal num2
    ) {
        String endpoint = "GET /api/calculate";
        Map<String, Object> params = Map.of("num1", num1, "num2", num2);

        try {
            BigDecimal result = calculationService.calculate(num1, num2);
            CalculationResponse response = new CalculationResponse(result);
            logger.logSuccess(endpoint, params, response);
            return response;
        } catch (Exception ex) {
            logger.logError(endpoint, params, ex);
            throw ex;
        }
    }
}
