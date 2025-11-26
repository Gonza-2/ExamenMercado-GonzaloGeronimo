package org.example.controller;

import org.example.dto.DnaRequest;
import org.example.dto.StatsResponse;
import org.example.service.MutantService;
import org.example.service.StatsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
public class MutantController {

    private final MutantService mutantService;
    private final StatsService statsService;

    public MutantController(MutantService mutantService, StatsService statsService) {
        this.mutantService = mutantService;
        this.statsService = statsService;
    }

    // Endpoint 1: Detectar mutante
    @PostMapping("/mutant")
    public ResponseEntity<Void> checkMutant(@Valid @RequestBody DnaRequest dnaRequest) {
        boolean isMutant = mutantService.analyzeDna(dnaRequest.getDna());
        if (isMutant) {
            return ResponseEntity.ok().build(); // 200 OK (Es mutante)
        } else {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); // 403 Forbidden (Es humano)
        }
    }

    // Endpoint 2: Estadísticas
    @GetMapping("/stats")
    public StatsResponse getStats() {
        return statsService.getStats();
    }

    @DeleteMapping("/mutant/{hash}")
    public ResponseEntity<String> deleteMutant(@PathVariable String hash) {
        boolean deleted = mutantService.deleteDna(hash);

        if (deleted) {
            return ResponseEntity.ok("Registro eliminado exitosamente.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontró registro con ese Hash.");
        }
    }
}