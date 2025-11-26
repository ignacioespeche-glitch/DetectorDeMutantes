package com.mercadolibre.mutant.repository;

import com.mercadolibre.mutant.entity.DnaRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface DnaRepository extends JpaRepository<DnaRecord, Long> {

    // Método para buscar si un ADN ya existe por su Hash
    Optional<DnaRecord> findByDnaHash(String dnaHash);

    // Método para contar cuántos mutantes o humanos hay (para /stats)
    long countByIsMutant(boolean isMutant);
}