package com.knowtes.worker.transcription;

public record TranscriptionResult(
        String text,
        String provider
) {
    public TranscriptionResult {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Transcription text must not be blank.");
        }
        if (provider == null || provider.isBlank()) {
            throw new IllegalArgumentException("Transcription provider must not be blank.");
        }
    }
}
