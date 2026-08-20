package com.knowtes.worker.knowte.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ExistingKnowteSummary(
        @NotBlank String id,
        @NotBlank @Size(max = 120) String title,
        @JsonProperty("tl_dr") @NotBlank @Size(max = 1_000) String tlDr
) {
}
