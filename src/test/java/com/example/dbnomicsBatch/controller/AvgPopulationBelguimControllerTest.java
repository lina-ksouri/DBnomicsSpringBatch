package com.example.dbnomicsBatch.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

class AvgPopulationBelguimControllerTest {

    private final JobOperator jobOperator = mock(JobOperator.class);
    private final Job job = mock(Job.class);
    private MockMvc mvc;

    @BeforeEach
    void setUp() throws Exception {
        JobExecution execution = mock(JobExecution.class);
        when(execution.getId()).thenReturn(123L);
        when(execution.getStatus()).thenReturn(BatchStatus.COMPLETED);
        when(execution.getAllFailureExceptions()).thenReturn(List.of());
        when(jobOperator.start(eq(job), any(JobParameters.class))).thenReturn(execution);
        mvc = MockMvcBuilders.standaloneSetup(new AvgPopulationBelguimController(jobOperator, job)).build();
    }

    @Test
    void sequentialModeProcessesOneItemPerChunk() throws Exception {
        MockHttpServletResponse response = mvc.perform(get("/startJob")
                .param("mode", "SEQUENTIEL").param("chunkSize", "100"))
                .andReturn().getResponse();

        assertThat(response.getStatus()).isEqualTo(200);
        assertThat(response.getContentAsString()).contains("\"statut\":\"COMPLETED\"");
        verify(jobOperator).start(eq(job), org.mockito.ArgumentMatchers.argThat(parameters ->
                "SEQUENTIEL".equals(parameters.getString("mode")) && Long.valueOf(1).equals(parameters.getLong("chunkSize"))));
    }

    @Test
    void chunkModeUsesRequestedSize() throws Exception {
        MockHttpServletResponse response = mvc.perform(get("/startJob")
                .param("mode", "CHUNK").param("chunkSize", "100"))
                .andReturn().getResponse();

        assertThat(response.getStatus()).isEqualTo(200);
        assertThat(response.getContentAsString()).contains("\"statut\":\"COMPLETED\"");
        verify(jobOperator).start(eq(job), org.mockito.ArgumentMatchers.argThat(parameters ->
                "CHUNK".equals(parameters.getString("mode")) && Long.valueOf(100).equals(parameters.getLong("chunkSize"))));
    }

    @Test
    void defaultsToChunksOfFifty() throws Exception {
        MockHttpServletResponse response = mvc.perform(get("/startJob")).andReturn().getResponse();

        assertThat(response.getStatus()).isEqualTo(200);
        assertThat(response.getContentAsString()).contains("\"statut\":\"COMPLETED\"");
        verify(jobOperator).start(eq(job), org.mockito.ArgumentMatchers.argThat(parameters ->
                "CHUNK".equals(parameters.getString("mode")) && Long.valueOf(50).equals(parameters.getLong("chunkSize"))));
    }
}
