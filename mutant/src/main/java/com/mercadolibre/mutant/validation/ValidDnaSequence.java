package com.mercadolibre.mutant.dto;

import com.mercadolibre.mutant.validation.DNASequenceValidatorConstraint;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class ValidDnaSequence {

    @DNASequenceValidatorConstraint
    @NotNull(message = "La lista de secuencias de ADN (dna) no puede ser nula.")
    private List<String> dna;

    // Constructor, getters y setters
    public List<String> getDna() {
        return dna;
    }

    public void setDna(List<String> dna) {
        this.dna = dna;
    }
}