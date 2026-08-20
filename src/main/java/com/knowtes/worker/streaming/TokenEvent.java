package com.knowtes.worker.streaming;

public record TokenEvent(String type, String delta) implements VoiceStreamEvent {

    public TokenEvent(String delta) {
        this("token", delta);
    }
}
