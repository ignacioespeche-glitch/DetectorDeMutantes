package com.mercadolibre.mutant.service;

import com.mercadolibre.mutant.entity.DnaRecord;
import com.mercadolibre.mutant.repository.DnaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MutantService {

    private final DnaRepository dnaRepository;
    private final MutantDetector mutantDetector;

    public boolean analyzeDna(String[] dna) {

        String hash = sha(dna);

        Optional<DnaRecord> cached = dnaRepository.findByDnaHash(hash);
        if (cached.isPresent()) return cached.get().isMutant();

        boolean mutant = mutantDetector.isMutant(dna);

        dnaRepository.save(DnaRecord.builder()
                .dnaHash(hash)
                .isMutant(mutant)
                .createdAt(LocalDateTime.now())
                .build());

        return mutant;
    }

    private String sha(String[] dna) {
        try {
            MessageDigest d = MessageDigest.getInstance("SHA-256");
            String j = String.join("", dna);
            byte[] h = d.digest(j.getBytes(StandardCharsets.UTF_8));

            StringBuilder sb = new StringBuilder();
            for (byte b : h) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (Exception e) {
            throw new RuntimeException("Hash error");
        }
    }
}

