package com.knowtes.worker.streaming;

import com.knowtes.worker.knowte.dto.GeneratedKnowte;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;

public class VoiceEventPublisher {

    private final SseEmitter emitter;

    public VoiceEventPublisher(SseEmitter emitter) {
        this.emitter = emitter;
    }

    public void transcribed(String text) throws IOException {
        send(new TranscribedEvent(text));
    }

    public void token(String delta) throws IOException {
        send(new TokenEvent(delta));
    }

    public void result(GeneratedKnowte knowte) throws IOException {
        send(new ResultEvent(knowte));
    }

    public void error(String message) {
        try {
            send(new ErrorEvent(message));
            emitter.complete();
        } catch (Exception exception) {
            emitter.completeWithError(exception);
        }
    }

    public void complete() {
        emitter.complete();
    }

    private void send(VoiceStreamEvent event) throws IOException {
        emitter.send(SseEmitter.event().data(event, MediaType.APPLICATION_JSON));
    }
}
