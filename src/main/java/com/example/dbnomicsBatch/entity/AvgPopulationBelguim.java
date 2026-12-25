package com.example.dbnomicsBatch.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@NoArgsConstructor
public class AvgPopulationBelguim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(nullable = false)
    private int annee;

    @Setter
    @Column(nullable = false)
    private String territory;

    @Setter
    @Column(name = "average_population_in_units", nullable = false)
    private long averagePopulationInUnits;
}
