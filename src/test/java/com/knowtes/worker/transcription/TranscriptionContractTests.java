package com.knowtes.worker.transcription;

import com.knowtes.worker.transcription.placeholder.PlaceholderAudioTranscriber;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TranscriptionContractTests {

    @Test
    void requestDefensivelyCopiesAudioBytes() {
        var original = new byte[]{1, 2, 3};
        var request = new TranscriptionRequest("note.ogg", "audio/ogg", original);

        original[0] = 9;
        var returned = request.audio();
        returned[1] = 9;

        assertThat(request.audio()).containsExactly(1, 2, 3);
    }

    @Test
    void placeholderImplementsTheProviderContract() {
        AudioTranscriber transcriber = new PlaceholderAudioTranscriber();

        var result = transcriber.transcribe(
                new TranscriptionRequest("note.ogg", "audio/ogg", new byte[]{1})
        );

        assertThat(result.text()).contains("note.ogg");
        assertThat(result.provider()).isEqualTo("placeholder");
    }

    @Test
    void resultRejectsBlankTranscription() {
        assertThatThrownBy(() -> new TranscriptionResult(" ", "provider"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not be blank");
    }
}
