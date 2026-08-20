package com.knowtes.worker.voice;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.server.ResponseStatusException;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AudioValidatorTests {

    private final AudioValidator validator = new AudioValidator();

    @Test
    void acceptsSupportedAudio() {
        var audio = new MockMultipartFile("audio", "note.webm", "audio/webm", new byte[]{1});

        validator.validate(audio);
    }

    @Test
    void rejectsEmptyAudio() {
        var audio = new MockMultipartFile("audio", "note.webm", "audio/webm", new byte[0]);

        assertThatThrownBy(() -> validator.validate(audio))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("audio file is required");
    }

    @Test
    void rejectsUnsupportedContentType() {
        var audio = new MockMultipartFile("audio", "note.txt", "text/plain", new byte[]{1});

        assertThatThrownBy(() -> validator.validate(audio))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("Unsupported audio type");
    }
}
