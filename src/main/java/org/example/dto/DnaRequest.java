package org.example.dto;

import lombok.Getter;
import lombok.Setter;
import org.example.validation.ValidDnaSequence;
import jakarta.validation.constraints.NotNull;

@Getter
@Setter
public class DnaRequest {

    @NotNull(message = "El ADN no puede ser nulo")
    @ValidDnaSequence
    private String[] dna;
}