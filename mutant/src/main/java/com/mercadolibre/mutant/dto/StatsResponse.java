package com.mercadolibre.mutant.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Value;

@Data
@Builder
@Value
public class StatsResponse {
    private final long countMutantDna;
    private final long countHumanDna;
    private final double ratio;
}