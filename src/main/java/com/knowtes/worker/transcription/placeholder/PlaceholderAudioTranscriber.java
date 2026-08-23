package com.knowtes.worker.transcription.placeholder;

import com.knowtes.worker.transcription.AudioTranscriber;
import com.knowtes.worker.transcription.TranscriptionRequest;
import com.knowtes.worker.transcription.TranscriptionResult;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(
        name = "knowtes.transcription.provider",
        havingValue = "placeholder",
        matchIfMissing = true
)
public class PlaceholderAudioTranscriber implements AudioTranscriber {

    @Override
    public TranscriptionResult transcribe(TranscriptionRequest request) {
        return new TranscriptionResult(
                "Transcription provider pending for " + request.filename(),
                "placeholder"
        );
    }
}
