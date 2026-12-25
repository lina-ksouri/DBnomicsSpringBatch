package com.example.dbnomicsBatch.batch.writer;

import com.example.dbnomicsBatch.entity.AvgPopulationBelguim;
import com.example.dbnomicsBatch.repository.AvgPopulationBelguimRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AvgPopulationBelguimWriter implements ItemWriter<AvgPopulationBelguim> {

    @Autowired
    private final AvgPopulationBelguimRepository repository;

    @Override
    public void write(Chunk<? extends AvgPopulationBelguim> chunk) {
        repository.saveAll(chunk.getItems());
    }
}
