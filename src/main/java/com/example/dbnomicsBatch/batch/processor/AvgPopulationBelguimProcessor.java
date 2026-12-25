package com.example.dbnomicsBatch.batch.processor;

import com.example.dbnomicsBatch.dto.AvgPopulationBelguimDto;
import com.example.dbnomicsBatch.entity.AvgPopulationBelguim;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class AvgPopulationBelguimProcessor implements ItemProcessor<AvgPopulationBelguimDto, AvgPopulationBelguim> {

    @Override
    public AvgPopulationBelguim process(AvgPopulationBelguimDto item) {
        if (item.territory() == null || item.territory().isBlank()) {
            throw new IllegalArgumentException("Le territoire ne doit pas etre vide");
        }
        AvgPopulationBelguim population = new AvgPopulationBelguim();
        population.setAnnee(item.annee());
        population.setTerritory(item.territory());
        population.setAveragePopulationInUnits(item.averagePopulationInUnits());
        return population;
    }
}
