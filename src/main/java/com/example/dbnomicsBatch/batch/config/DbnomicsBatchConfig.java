package com.example.dbnomicsBatch.batch.config;

import com.example.dbnomicsBatch.dto.AvgPopulationBelguimDto;
import com.example.dbnomicsBatch.entity.AvgPopulationBelguim;
import org.springframework.batch.core.configuration.annotation.JobScope;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemStreamReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class DbnomicsBatchConfig {

    private final ItemStreamReader<AvgPopulationBelguimDto> avgPopulationReader;
    private final ItemProcessor<AvgPopulationBelguimDto, AvgPopulationBelguim> avgPopulationProcessor;
    private final ItemWriter<AvgPopulationBelguim> avgPopulationWriter;

    public DbnomicsBatchConfig(ItemStreamReader<AvgPopulationBelguimDto> avgPopulationReader, ItemProcessor<AvgPopulationBelguimDto, AvgPopulationBelguim> avgPopulationProcessor, ItemWriter<AvgPopulationBelguim> avgPopulationWriter) {
        this.avgPopulationReader = avgPopulationReader;
        this.avgPopulationProcessor = avgPopulationProcessor;
        this.avgPopulationWriter = avgPopulationWriter;
    }

    @Bean
    @JobScope
    public Step step(JobRepository jobRepository, PlatformTransactionManager transactionManager,
                     @Value("#{jobParameters['chunkSize']}") Long chunkSize) {
        return new StepBuilder("importPopulationStep", jobRepository)
                .<AvgPopulationBelguimDto, AvgPopulationBelguim>chunk(chunkSize.intValue())
                .transactionManager(transactionManager)
                .reader(avgPopulationReader)
                .processor(avgPopulationProcessor)
                .writer(avgPopulationWriter)
                .build();
    }

    @Bean
    public Job job(JobRepository jobRepository, Step step) {
        return new JobBuilder("importPopulationJob", jobRepository)
                .start(step)
                .build();
    }
}
