package com.knowtes.worker.transcription;

import java.util.Arrays;

public record TranscriptionRequest(
        String filename,
        String contentType,
        byte[] audio
) {
    public TranscriptionRequest {
        audio = Arrays.copyOf(audio, audio.length);
    }

    @Override
    public byte[] audio() {
        return Arrays.copyOf(audio, audio.length);
    }
}
