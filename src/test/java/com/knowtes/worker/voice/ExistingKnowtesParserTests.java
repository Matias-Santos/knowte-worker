package com.knowtes.worker.voice;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExistingKnowtesParserTests {

    private final ExistingKnowtesParser parser = new ExistingKnowtesParser(JsonMapper.builder().build());

    @Test
    void parsesExistingKnowteContext() {
        var knowtes = parser.parse("""
                [{"id":"knowte-123","title":"Existing","tl_dr":"Existing summary"}]
                """);

        assertThat(knowtes).hasSize(1);
        assertThat(knowtes.getFirst().id()).isEqualTo("knowte-123");
        assertThat(knowtes.getFirst().tlDr()).isEqualTo("Existing summary");
    }

    @Test
    void rejectsMalformedContext() {
        assertThatThrownBy(() -> parser.parse("not-json"))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("valid JSON array");
    }

    @Test
    void acceptsUtf8BomFromWindowsGeneratedFiles() {
        var knowtes = parser.parse("\uFEFF[{\"id\":\"knowte-123\",\"title\":\"Existing\",\"tl_dr\":\"Summary\"}]");

        assertThat(knowtes).hasSize(1);
        assertThat(knowtes.getFirst().id()).isEqualTo("knowte-123");
    }
}
