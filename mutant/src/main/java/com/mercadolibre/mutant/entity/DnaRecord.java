package com.mercadolibre.mutant.entity;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDateTime;

// Anotaciones de Lombok para reducir código repetitivo (getters, setters, constructores)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "dna_records", indexes = {
        // Índice crucial para la búsqueda rápida por hash (Optimización O(log N))
        @Index(name = "idx_dna_hash", columnList = "dna_hash"),
        // Índice para las estadísticas
        @Index(name = "idx_is_mutant", columnList = "is_mutant")
})
public class DnaRecord implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Campo CRÍTICO: Hash SHA-256 del ADN. ÚNICO para evitar duplicados (4 puntos).
    @Column(name = "dna_hash", unique = true, nullable = false)
    private String dnaHash;

    @Column(name = "is_mutant", nullable = false)
    private boolean isMutant;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}