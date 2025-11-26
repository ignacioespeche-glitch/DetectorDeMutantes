package com.mercadolibre.mutant.controller;

import com.mercadolibre.mutant.dto.DnaRequest;
import com.mercadolibre.mutant.dto.StatsResponse;
import com.mercadolibre.mutant.service.MutantService;
import com.mercadolibre.mutant.service.StatsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class MutantController {

    private final MutantService mutantService;
    private final StatsService statsService;

    /**
     * Endpoint POST /mutant
     * Recibe una secuencia de ADN y determina si es mutante.
     * Retorna HTTP 200 OK si es mutante, o HTTP 403 Forbidden si es humano.
     */
    @PostMapping("/mutant")
    public ResponseEntity<Void> isMutant(@Valid @RequestBody DnaRequest dnaRequest) {

        // El @Valid asegura que DnaRequest pase todas las validaciones (NxN, ATCG) antes de llegar aquí.

        // Llamada a la lógica principal del servicio.
        boolean isMutant = mutantService.analyzeDna(dnaRequest.getDna());

        if (isMutant) {
            // Si es mutante, devolvemos 200 OK
            return ResponseEntity.ok().build();
        } else {
            // Si NO es mutante, devolvemos 403 Forbidden (requisito de la prueba)
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
    }

    /**
     * Endpoint GET /stats
     * Retorna las estadísticas de las verificaciones de ADN.
     */
    @GetMapping("/stats")
    public ResponseEntity<StatsResponse> getStats() {

        // Llamada al servicio para obtener los conteos y el ratio.
        StatsResponse stats = statsService.getStats();

        // Devolvemos 200 OK con el objeto JSON de estadísticas.
        return ResponseEntity.ok(stats);
    }
}