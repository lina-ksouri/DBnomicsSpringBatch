package com.example.dbnomicsBatch.batch.reader;

import com.example.dbnomicsBatch.dto.AvgPopulationBelguimDto;
import org.springframework.batch.infrastructure.item.ExecutionContext;
import org.springframework.batch.infrastructure.item.ItemStreamReader;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

@Component
public class AvgPopulationBelguimReader implements ItemStreamReader<AvgPopulationBelguimDto> {

    private final FlatFileItemReader<AvgPopulationBelguimDto> delegate;

    public AvgPopulationBelguimReader() {
        delegate = new FlatFileItemReaderBuilder<AvgPopulationBelguimDto>()
                .name("avgPopulationReader")
                .resource(new ClassPathResource("data/Average_population_Belguim.csv"))
                .encoding("UTF-8")
                .linesToSkip(1)
                .delimited()
                .names("annee", "territory", "averagePopulationInUnits")
                .fieldSetMapper(fields -> new AvgPopulationBelguimDto(
                        fields.readInt("annee"),
                        fields.readString("territory"),
                        fields.readLong("averagePopulationInUnits")))
                .build();
    }

    @Override
    public AvgPopulationBelguimDto read() throws Exception {
        return delegate.read();
    }

    @Override
    public void open(ExecutionContext executionContext) {
        delegate.open(executionContext);
    }

    @Override
    public void update(ExecutionContext executionContext) {
        delegate.update(executionContext);
    }

    @Override
    public void close() {
        delegate.close();
    }
}
