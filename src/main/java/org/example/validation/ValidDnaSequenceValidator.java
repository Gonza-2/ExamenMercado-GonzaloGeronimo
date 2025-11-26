package org.example.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Set;

public class ValidDnaSequenceValidator implements ConstraintValidator<ValidDnaSequence, String[]> {

    private static final Set<Character> VALID_CHARACTERS = Set.of('A', 'T', 'C', 'G');

    @Override
    public boolean isValid(String[] dna, ConstraintValidatorContext context) {
        if (dna == null || dna.length == 0) {
            return false; // Es inválido si es nulo o vacío
        }

        int n = dna.length;
        for (String row : dna) {
            // Validar que sea NxN (filas igual longitud que el array)
            if (row == null || row.length() != n) {
                return false;
            }
            // Validar caracteres
            for (char c : row.toCharArray()) {
                if (!VALID_CHARACTERS.contains(c)) {
                    return false;
                }
            }
        }
        return true; // Si pasó todo, es válido
    }
}