package com.mercadolibre.mutant.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DnaRequest {

    @NotNull(message = "dna cannot be null")
    @NotEmpty(message = "dna cannot be empty")
    private String[] dna;

}
