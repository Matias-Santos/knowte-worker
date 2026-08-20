package com.knowtes.worker.knowte.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record KnowteLink(
        @NotBlank String to,
        @NotNull LinkType type
) {
}
