package com.knowtes.worker.knowte.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GenerateKnowteRequest(
        @NotBlank String jobId,

        @NotBlank String userId,

        @NotBlank
        @Size(max = 50_000)
        String sourceText
) {
}