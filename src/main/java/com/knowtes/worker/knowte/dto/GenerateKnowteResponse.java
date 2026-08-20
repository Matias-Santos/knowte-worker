package com.knowtes.worker.knowte.dto;

public record GenerateKnowteResponse(
        String jobId,
        String title,
        String content,
        String status
) {
}