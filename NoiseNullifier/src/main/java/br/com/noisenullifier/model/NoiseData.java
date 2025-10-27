package br.com.noisenullifier.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class NoiseData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String noiseType; // Ex.: "liquidificador"
    private double[] frequencies; // Representação do som
}
