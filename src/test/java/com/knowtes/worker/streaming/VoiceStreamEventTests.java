package com.knowtes.worker.streaming;

import com.knowtes.worker.knowte.dto.GeneratedKnowte;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class VoiceStreamEventTests {

    private final JsonMapper jsonMapper = JsonMapper.builder().build();

    @Test
    void serializesEventsUsingTheLegacyWorkerEnvelope() throws Exception {
        var knowte = new GeneratedKnowte(
                "Title", "Summary", "Content", "Insight", 0.8,
                "Reasoning", "placeholder", List.of()
        );

        assertThat(jsonMapper.writeValueAsString(new TranscribedEvent("hello")))
                .isEqualTo("{\"type\":\"transcribed\",\"text\":\"hello\"}");
        assertThat(jsonMapper.writeValueAsString(new TokenEvent("chunk")))
                .isEqualTo("{\"type\":\"token\",\"delta\":\"chunk\"}");
        assertThat(jsonMapper.writeValueAsString(new ResultEvent(knowte)))
                .contains("\"type\":\"result\"", "\"knowte\"");
        assertThat(jsonMapper.writeValueAsString(new ErrorEvent("failed")))
                .isEqualTo("{\"type\":\"error\",\"message\":\"failed\"}");
    }
}
