package com.example.dbnomicsBatch.controller;

import org.springframework.batch.core.BatchStatus;

import java.util.List;

public record ResultatJob(long executionId,
                          BatchStatus statut,
                          Long dureeMs,
                          List<String> erreurs
)  {
}
