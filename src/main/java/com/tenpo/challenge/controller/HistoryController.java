package com.tenpo.challenge.controller;

import com.tenpo.challenge.persistence.CallHistoryEntity;
import com.tenpo.challenge.persistence.CallHistoryRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Tag(name = "History", description = "Consulta del historial de llamadas")
public class HistoryController {

    private final CallHistoryRepository repo;

    public HistoryController(CallHistoryRepository repo) {
        this.repo = repo;
    }

    @Operation(
            summary = "Obtiene historial paginado de llamadas",
            description = "Devuelve el historial (ordenado por fecha descendente) con page/size.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Historial retornado correctamente"),
                    @ApiResponse(responseCode = "400", description = "Parámetros inválidos")
            }
    )
    @GetMapping("/history")
    public Page<CallHistoryEntity> history(
            @Parameter(description = "Número de página (0-based)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Tamaño de página", example = "20")
            @RequestParam(defaultValue = "20") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return repo.findAllByOrderByCreatedAtDesc(pageable);
    }
}
