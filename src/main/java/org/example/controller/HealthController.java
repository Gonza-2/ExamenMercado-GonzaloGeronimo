package org.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.time.LocalDateTime;

@RestController
public class HealthController {

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> checkHealth() {
        // Respondemos un JSON simple diciendo que estamos vivos
        Map<String, Object> status = Map.of(
                "status", "UP",
                "timestamp", LocalDateTime.now(),
                "service", "Mutant Detector API",
                "version", "1.0.0"
        );
        return ResponseEntity.ok(status);
    }
}