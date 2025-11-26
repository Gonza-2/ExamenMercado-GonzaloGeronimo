package org.example.service;
import org.springframework.transaction.annotation.Transactional;
import org.example.entity.DnaRecord;
import org.example.repository.DnaRecordRepository;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Optional;

@Service
public class MutantService {

    private final MutantDetector mutantDetector;
    private final DnaRecordRepository dnaRecordRepository;

    public MutantService(MutantDetector mutantDetector, DnaRecordRepository dnaRecordRepository) {
        this.mutantDetector = mutantDetector;
        this.dnaRecordRepository = dnaRecordRepository;
    }

    public boolean analyzeDna(String[] dna) {
        // 1. Calculamos el Hash del ADN para no guardar cadenas gigantes repetidas
        String hash = generateDnaHash(dna);

        // 2. Verificamos si ya existe en la base de datos (Caché)
        Optional<DnaRecord> existingRecord = dnaRecordRepository.findByDnaHash(hash);
        if (existingRecord.isPresent()) {
            return existingRecord.get().isMutant();
        }

        // 3. Si es nuevo, usamos el algoritmo detector
        boolean isMutant = mutantDetector.isMutant(dna);

        // 4. Guardamos el resultado para el futuro
        DnaRecord newRecord = new DnaRecord(hash, isMutant);
        dnaRecordRepository.save(newRecord);

        return isMutant;
    }

    @Transactional // Necesario para operaciones de borrado/escritura
    public boolean deleteDna(String hash) {
        // Primero verificamos si existe
        Optional<DnaRecord> existing = dnaRecordRepository.findByDnaHash(hash);

        if (existing.isPresent()) {
            dnaRecordRepository.deleteByDnaHash(hash);
            return true; // Se borró con éxito
        }
        return false; // No existía
    }

    private String generateDnaHash(String[] dna) {
        try {
            // Unimos todo el array en un solo String para hashear
            String joinedDna = String.join("", dna);
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodedhash = digest.digest(joinedDna.getBytes(StandardCharsets.UTF_8));

            // Convertimos bytes a Hexadecimal
            StringBuilder hexString = new StringBuilder();
            for (byte b : encodedhash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error al calcular Hash SHA-256", e);
        }
    }
}