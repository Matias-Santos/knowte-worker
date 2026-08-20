package com.knowtes.worker.streaming;

import com.knowtes.worker.knowte.dto.GeneratedKnowte;

public record ResultEvent(String type, GeneratedKnowte knowte) implements VoiceStreamEvent {

    public ResultEvent(GeneratedKnowte knowte) {
        this("result", knowte);
    }
}
