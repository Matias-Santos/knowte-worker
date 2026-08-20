package com.knowtes.worker.streaming;

public sealed interface VoiceStreamEvent permits TranscribedEvent, TokenEvent, ResultEvent, ErrorEvent {

    String type();
}
