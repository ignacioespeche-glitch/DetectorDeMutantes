package com.mercadolibre.mutant.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MutantDetectorTest {

    private final MutantDetector detector = new MutantDetector();

    @Test
    void isMutant_ShouldReturnTrue_WhenHorizontalSequence() {
        String[] dna = {
                "AAAA",
                "TGCT",
                "TGCT",
                "TGCT"
        };

        assertTrue(detector.isMutant(dna));
    }

    @Test
    void isMutant_ShouldReturnTrue_WhenVerticalSequence() {
        String[] dna = {
                "ATGCGA",
                "ATGTGC",
                "ATATGT",
                "ATAAGG",
                "ACCCTA",
                "ACACTG"
        };

        assertTrue(detector.isMutant(dna));
    }

    @Test
    void isMutant_ShouldReturnFalse_WhenNoSequenceFound() {
        String[] dna = {
                "ATGCGA",
                "CAGTGC",
                "TTATTT",
                "AGACGG",
                "GCGTCA",
                "TCACTG"
        };

        assertFalse(detector.isMutant(dna));
    }

    @Test
    void isMutant_ShouldThrowException_WhenInvalidCharacters() {
        String[] dna = {
                "ATBXGA",
                "CAGTGC",
                "TTATTT",
                "AGACGG",
                "GCGTCA",
                "TCACTG"
        };

        assertThrows(IllegalArgumentException.class, () -> detector.isMutant(dna));
    }
}
