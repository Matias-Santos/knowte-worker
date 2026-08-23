package com.knowtes.worker.transcription;

public class TranscriptionProviderException extends RuntimeException {

    public TranscriptionProviderException(String message) {
        super(message);
    }

    public TranscriptionProviderException(String message, Throwable cause) {
        super(message, cause);
    }
}
