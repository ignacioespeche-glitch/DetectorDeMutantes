package com.mercadolibre.mutant.service;

import com.mercadolibre.mutant.dto.StatsResponse; // Usamos StatsResponse.java que tienes en dto

public interface StatsService {

    /**
     * Obtiene las estadísticas de las secuencias de ADN procesadas.
     * Consulta el repositorio para obtener los conteos de ADN mutante y humano
     * y calcula la proporción (ratio).
     * * @return Un objeto StatsResponse con los conteos y la proporción.
     */
    StatsResponse getStats();
}