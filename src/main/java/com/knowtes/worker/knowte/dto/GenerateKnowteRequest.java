package com.knowtes.worker.knowte.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record GenerateKnowteRequest(
        @NotBlank
        @Size(max = 50_000)
        String sourceText,

        @NotNull
        @Size(max = 500)
        List<@jakarta.validation.Valid ExistingKnowteSummary> knowtes
) {
    public GenerateKnowteRequest {
        knowtes = knowtes == null ? List.of() : List.copyOf(knowtes);
    }
}
