package com.mercadolibre.mutant.service;

import com.mercadolibre.mutant.dto.StatsResponse;
import com.mercadolibre.mutant.repository.DnaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StatsServiceImpl implements StatsService {

    private final DnaRepository dnaRepository;

    @Override
    public StatsResponse getStats() {
        // 1. Obtener los conteos del repositorio (Base de Datos)
        long countMutantDna = dnaRepository.countByIsMutant(true);
        long countHumanDna = dnaRepository.countByIsMutant(false);

        // El conteo total es la suma de ambos
        long totalCount = countMutantDna + countHumanDna;

        // 2. Calcular el ratio (proporción)
        double ratio = 0.0;
        if (totalCount > 0) {
            // Se calcula como (Mutantes / Humanos) o 0 si no hay humanos
            // Se usa el operador ternario para evitar división por cero
            ratio = (double) countMutantDna / countHumanDna;
        }

        // 3. Devolver el DTO de respuesta
        return StatsResponse.builder()
                .countMutantDna(countMutantDna)
                .countHumanDna(countHumanDna)
                .ratio(ratio)
                .build();
    }
}