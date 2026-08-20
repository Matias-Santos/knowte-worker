package com.knowtes.worker.voice;

public record VoiceUploadResponse(
        String status,
        String filename,
        String contentType,
        long size,
        int existingKnowteCount
) {
}
