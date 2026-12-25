package com.example.dbnomicsBatch.controller;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/")
public class AvgPopulationBelguimController {

    public enum ModeTraitement {
        SEQUENTIEL, CHUNK
    }

    private final JobOperator jobOperator;
    private final Job job;

    public AvgPopulationBelguimController(JobOperator jobOperator, Job job) {
        this.jobOperator = jobOperator;
        this.job = job;
    }

    @GetMapping("/startJob")
    public ResultatJob loadDataAvgPopulation(
            @RequestParam(defaultValue = "50") int chunkSize,
            @RequestParam(defaultValue = "CHUNK") ModeTraitement mode) throws Exception {

        if (chunkSize < 1) {
            throw new IllegalArgumentException("chunkSize doit être supérieur à zéro");
        }


        long tailleLot = mode == ModeTraitement.SEQUENTIEL ? 1L : chunkSize;
        JobParameters parameters = new JobParametersBuilder()
                .addLong("executionTime", System.currentTimeMillis())
                .addString("mode", mode.name())
                .addLong("chunkSize", tailleLot)
                .toJobParameters();

        JobExecution execution = jobOperator.start(job, parameters);
        List<String> erreurs = execution.getAllFailureExceptions().stream()
                .map(Throwable::getMessage)
                .toList();

        var debut = execution.getStartTime();
        var fin = execution.getEndTime();

        Long dureeMs = debut != null && fin != null
                ? java.time.Duration.between(debut, fin).toMillis()
                : null;

        return new ResultatJob(execution.getId(), execution.getStatus(),dureeMs, erreurs);
    }
}
