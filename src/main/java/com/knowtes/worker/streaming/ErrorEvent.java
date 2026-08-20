package com.knowtes.worker.streaming;

public record ErrorEvent(String type, String message) implements VoiceStreamEvent {

    public ErrorEvent(String message) {
        this("error", message);
    }
}
