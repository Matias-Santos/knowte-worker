package com.knowtes.worker.streaming;

public record TranscribedEvent(String type, String text) implements VoiceStreamEvent {

    public TranscribedEvent(String text) {
        this("transcribed", text);
    }
}
