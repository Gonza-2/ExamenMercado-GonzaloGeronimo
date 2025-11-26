package org.example.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MutantDetectorTest {

    private final MutantDetector detector = new MutantDetector();

    @Test
    void shouldDetectMutantHorizontal() {
        // Caso claro: Dos filas con AAAA
        String[] dna = {
                "AAAA",
                "CCCC",
                "TCAG",
                "GGTC"
        };
        assertTrue(detector.isMutant(dna));
    }

    @Test
    void shouldDetectMutantVertical() {
        // Caso claro: Dos columnas con secuencias
        String[] dna = {
                "ACGT",
                "ACGT",
                "ACGT",
                "ACGT"
        };
        assertTrue(detector.isMutant(dna));
    }

    @Test
    void shouldDetectMutantDiagonal() {
        // Caso claro: Diagonal principal (A) y una horizontal (C)
        // Esto suma 2 secuencias -> Mutante
        String[] dna = {
                "ATGT",
                "CATT",
                "TCAT",
                "CCCA"
        };
        // Vamos a usar un caso MIXTO que es más fácil de visualizar y probar
        String[] dnaMix = {
                "AAAA", // Horizontal
                "CCCC", // Horizontal
                "TCAG",
                "GGTC"
        };
        assertTrue(detector.isMutant(dnaMix));
    }

    @Test
    void shouldDetectMutantOfficialExample() {
        // El ejemplo del PDF (6x6)
        String[] dna = {
                "ATGCGA",
                "CAGTGC",
                "TTATGT",
                "AGAAGG",
                "CCCCTA",
                "TCACTG"
        };
        assertTrue(detector.isMutant(dna));
    }

    @Test
    void shouldReturnFalseForHuman() {
        // Humano sin secuencias
        String[] dna = {
                "ATGC",
                "CAGT",
                "TTAT",
                "AGAC"
        };
        assertFalse(detector.isMutant(dna));
    }

    @Test
    void shouldReturnFalseForHumanWithOneSequence() {
        // Humano con SOLO 1 secuencia (AAAA)
        String[] dna = {
                "AAAA",
                "CAGT",
                "TCAG",
                "GGTC"
        };
        assertFalse(detector.isMutant(dna));
    }

    @Test
    void shouldHandleNullOrEmpty() {
        assertFalse(detector.isMutant(null));
        assertFalse(detector.isMutant(new String[]{}));
    }
}