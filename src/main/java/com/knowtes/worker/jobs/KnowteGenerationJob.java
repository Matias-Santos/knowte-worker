package com.knowtes.worker.jobs;

import com.knowtes.worker.knowte.dto.ExistingKnowteSummary;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record KnowteGenerationJob(
        UUID jobId,
        String sourceText,
        List<ExistingKnowteSummary> knowtes,
        Instant submittedAt
) {
    public KnowteGenerationJob {
        if (jobId == null || sourceText == null || sourceText.isBlank() || submittedAt == null) {
            throw new IllegalArgumentException("A job id, source text, and submission time are required.");
        }
        knowtes = knowtes == null ? List.of() : List.copyOf(knowtes);
    }

    public static KnowteGenerationJob create(String sourceText, List<ExistingKnowteSummary> knowtes) {
        return new KnowteGenerationJob(UUID.randomUUID(), sourceText, knowtes, Instant.now());
    }
}
