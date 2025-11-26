package com.mercadolibre.mutant.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.List;

public class DNASequenceValidator implements ConstraintValidator<DNASequenceValidatorConstraint, List<String>> {

    @Override
    public boolean isValid(List<String> dnaSequences, ConstraintValidatorContext context) {
        if (dnaSequences == null || dnaSequences.isEmpty()) {
            return false;
        }

        int n = dnaSequences.size();

        for (String row : dnaSequences) {
            // 1. Verificar matriz NxN
            if (row == null || row.length() != n) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("La matriz de secuencias de ADN debe ser cuadrada (NxN).")
                        .addConstraintViolation();
                return false;
            }

            // 2. Verificar caracteres válidos (A, T, C, G)
            if (!row.toUpperCase().matches("^[ATCG]+$")) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("La secuencia de ADN contiene caracteres no válidos. Solo se permiten 'A', 'T', 'C', 'G'.")
                        .addConstraintViolation();
                return false;
            }
        }

        return true;
    }
}