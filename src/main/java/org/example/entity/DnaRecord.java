package org.example.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "dna_records")
@Getter
@Setter
@NoArgsConstructor
public class DnaRecord implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Guardamos el HASH del ADN.
    // unique = true es CRÍTICO: impide que se guarden duplicados a nivel de Base de Datos.
    @Column(unique = true, nullable = false)
    private String dnaHash;

    private boolean isMutant;

    private LocalDateTime createdAt;

    // Constructor personalizado para facilitar la creación
    public DnaRecord(String dnaHash, boolean isMutant) {
        this.dnaHash = dnaHash;
        this.isMutant = isMutant;
        this.createdAt = LocalDateTime.now();
    }
}