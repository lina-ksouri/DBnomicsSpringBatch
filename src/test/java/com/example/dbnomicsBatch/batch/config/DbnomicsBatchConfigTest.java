package com.example.dbnomicsBatch.batch.config;

import com.example.dbnomicsBatch.dto.AvgPopulationBelguimDto;
import com.example.dbnomicsBatch.batch.processor.AvgPopulationBelguimProcessor;
import com.example.dbnomicsBatch.batch.reader.AvgPopulationBelguimReader;
import com.example.dbnomicsBatch.batch.writer.AvgPopulationBelguimWriter;
import com.example.dbnomicsBatch.entity.AvgPopulationBelguim;
import com.example.dbnomicsBatch.repository.AvgPopulationBelguimRepository;
import org.junit.jupiter.api.Test;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.JobInstance;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.scope.JobScope;
import org.springframework.batch.core.scope.context.JobSynchronizationManager;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ExecutionContext;
import org.springframework.batch.infrastructure.item.ItemStreamReader;
import org.springframework.batch.infrastructure.support.transaction.ResourcelessTransactionManager;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class DbnomicsBatchConfigTest {

    @Test
    void readsAllCsvRowsAndMapsFirstAndLast() throws Exception {
        ItemStreamReader<AvgPopulationBelguimDto> reader = new AvgPopulationBelguimReader();
        reader.open(new ExecutionContext());
        try {
            AvgPopulationBelguimDto first = reader.read();
            AvgPopulationBelguimDto last = first;
            int count = 1;
            AvgPopulationBelguimDto next;
            while ((next = reader.read()) != null) {
                last = next;
                count++;
            }
            assertThat(first).isEqualTo(new AvgPopulationBelguimDto(1995, "Aalst", 260712));
            assertThat(last).isEqualTo(new AvgPopulationBelguimDto(2023, "Ypres", 108308));
            assertThat(count).isEqualTo(1632);
        } finally {
            reader.close();
        }
    }

    @Test
    void mapsDtoToEntity() throws Exception {
        AvgPopulationBelguim population = new AvgPopulationBelguimProcessor()
                .process(new AvgPopulationBelguimDto(1995, "Aalst", 260712));

        assertThat(population.getAnnee()).isEqualTo(1995);
        assertThat(population.getTerritory()).isEqualTo("Aalst");
        assertThat(population.getAveragePopulationInUnits()).isEqualTo(260712);
    }

    @Test
    void rejectsBlankTerritory() {
        assertThatThrownBy(() -> new AvgPopulationBelguimProcessor()
                .process(new AvgPopulationBelguimDto(1995, " ", 260712)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Le territoire ne doit pas etre vide");
    }

    @Test
    void writesTheEntitiesInTheChunk() throws Exception {
        AvgPopulationBelguimRepository repository = mock(AvgPopulationBelguimRepository.class);
        AvgPopulationBelguim population = new AvgPopulationBelguim();
        population.setAnnee(1995);
        population.setTerritory("Aalst");
        population.setAveragePopulationInUnits(260712);

        new AvgPopulationBelguimWriter(repository).write(Chunk.of(population));

        verify(repository).saveAll(List.of(population));
    }

    @Test
    void processesItemsIndividuallyWithChunkSizeOne() throws Exception {
        assertThat(runStepAndCaptureChunkSizes(1)).containsExactly(1, 1, 1, 1, 1);
    }

    @Test
    void processesItemsInChunksIncludingTheFinalPartialChunk() throws Exception {
        assertThat(runStepAndCaptureChunkSizes(2)).containsExactly(2, 2, 1);
    }

    private List<Integer> runStepAndCaptureChunkSizes(int chunkSize) throws Exception {
        AvgPopulationBelguimDto dto = new AvgPopulationBelguimDto(1995, "Aalst", 260712);
        Iterator<AvgPopulationBelguimDto> items = List.of(dto, dto, dto, dto, dto).iterator();
        ItemStreamReader<AvgPopulationBelguimDto> reader = () -> items.hasNext() ? items.next() : null;
        List<Integer> sizes = new ArrayList<>();
        DbnomicsBatchConfig config = new DbnomicsBatchConfig(
                reader, new AvgPopulationBelguimProcessor(), chunk -> sizes.add(chunk.size()));
        JobRepository jobRepository = mock(JobRepository.class);
        Step step = config.step(jobRepository, new ResourcelessTransactionManager(), (long) chunkSize);
        JobExecution jobExecution = new JobExecution(1L,
                new JobInstance(1L, "importPopulationJob"),
                new JobParametersBuilder().addLong("chunkSize", (long) chunkSize).toJobParameters());
        StepExecution stepExecution = new StepExecution("importPopulationStep", jobExecution);

        step.execute(stepExecution);

        assertThat(stepExecution.getStatus()).isEqualTo(BatchStatus.COMPLETED);
        assertThat(stepExecution.getWriteCount()).isEqualTo(5);
        return sizes;
    }

    @Test
    void discoversComponentsAndBuildsJob() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
            context.registerBean(JobRepository.class, () -> mock(JobRepository.class));
            context.registerBean(PlatformTransactionManager.class, () -> mock(PlatformTransactionManager.class));
            context.registerBean(AvgPopulationBelguimRepository.class, () -> mock(AvgPopulationBelguimRepository.class));
            context.getBeanFactory().registerScope("job", new JobScope());
            context.scan("com.example.dbnomicsBatch.batch");
            context.refresh();

            assertThat(context.getBeansOfType(AvgPopulationBelguimProcessor.class)).hasSize(1);
            assertThat(context.getBeansOfType(AvgPopulationBelguimWriter.class)).hasSize(1);
            assertThat(context.getBean(Job.class).getName()).isEqualTo("importPopulationJob");
            JobExecution execution = new JobExecution(1L,
                    new JobInstance(1L, "importPopulationJob"),
                    new JobParametersBuilder().addLong("chunkSize", 50L).toJobParameters());
            JobSynchronizationManager.register(execution);
            try {
                assertThat(context.getBean(Step.class).getName()).isEqualTo("importPopulationStep");
            } finally {
                JobSynchronizationManager.release();
            }
        }
    }
}
