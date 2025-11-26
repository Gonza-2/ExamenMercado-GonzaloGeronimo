package org.example.service;

import org.springframework.stereotype.Component;
import java.util.Set;

@Component
public class MutantDetector {

    private static final int SEQUENCE_LENGTH = 4;
    private static final Set<Character> VALID_BASES = Set.of('A', 'T', 'C', 'G');

    public boolean isMutant(String[] dna) {
        if (dna == null || dna.length == 0) return false;
        int n = dna.length;
        char[][] matrix = new char[n][n];

        // Validación y carga
        for (int i = 0; i < n; i++) {
            if (dna[i] == null || dna[i].length() != n) return false;
            for (int j = 0; j < n; j++) {
                char c = dna[i].charAt(j);
                if (!VALID_BASES.contains(c)) return false;
                matrix[i][j] = c;
            }
        }

        int sequenceCount = 0;

        // Recorrido único
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                // Horizontal
                if (j <= n - SEQUENCE_LENGTH) {
                    if (check(matrix, i, j, 0, 1)) {
                        sequenceCount++;
                        if (sequenceCount > 1) return true;
                    }
                }

                // Vertical
                if (i <= n - SEQUENCE_LENGTH) {
                    if (check(matrix, i, j, 1, 0)) {
                        sequenceCount++;
                        if (sequenceCount > 1) return true;
                    }
                }

                // Diagonal \
                if (i <= n - SEQUENCE_LENGTH && j <= n - SEQUENCE_LENGTH) {
                    if (check(matrix, i, j, 1, 1)) {
                        sequenceCount++;
                        if (sequenceCount > 1) return true;
                    }
                }

                // Diagonal /
                if (i >= SEQUENCE_LENGTH - 1 && j <= n - SEQUENCE_LENGTH) {
                    if (check(matrix, i, j, -1, 1)) {
                        sequenceCount++;
                        if (sequenceCount > 1) return true;
                    }
                }
            }
        }
        return false;
    }

    // Método genérico para verificar cualquier dirección
    // dx, dy definen la dirección (0,1 horizontal, 1,0 vertical, etc)
    private boolean check(char[][] matrix, int row, int col, int dx, int dy) {
        char first = matrix[row][col];
        for (int k = 1; k < SEQUENCE_LENGTH; k++) {
            if (matrix[row + k * dx][col + k * dy] != first) {
                return false;
            }
        }
        return true;
    }
}