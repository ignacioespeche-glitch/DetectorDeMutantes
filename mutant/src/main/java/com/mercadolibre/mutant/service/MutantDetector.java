package com.mercadolibre.mutant.service;

import org.springframework.stereotype.Component;

@Component
public class MutantDetector {

    private static final int N = 4;

    public boolean isMutant(String[] dna) {

        int size = dna.length;

        // validar NxN
        for (String row : dna) {
            if (row.length() != size) {
                throw new IllegalArgumentException("DNA must be NxN");
            }
            if (!row.matches("[ATCG]+")) {
                throw new IllegalArgumentException("Invalid DNA characters");
            }
        }

        char[][] m = new char[size][size];

        for (int i = 0; i < size; i++) {
            m[i] = dna[i].toCharArray();
        }

        int count = 0;

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {

                if (c + 3 < size) {
                    if (m[r][c] == m[r][c + 1] &&
                            m[r][c] == m[r][c + 2] &&
                            m[r][c] == m[r][c + 3]) count++;
                }

                if (r + 3 < size) {
                    if (m[r][c] == m[r + 1][c] &&
                            m[r][c] == m[r + 2][c] &&
                            m[r][c] == m[r + 3][c]) count++;
                }

                if (r + 3 < size && c + 3 < size) {
                    if (m[r][c] == m[r + 1][c + 1] &&
                            m[r][c] == m[r + 2][c + 2] &&
                            m[r][c] == m[r + 3][c + 3]) count++;
                }

                if (r - 3 >= 0 && c + 3 < size) {
                    if (m[r][c] == m[r - 1][c + 1] &&
                            m[r][c] == m[r - 2][c + 2] &&
                            m[r][c] == m[r - 3][c + 3]) count++;
                }

                if (count > 1) return true;
            }
        }

        return false;
    }
}

