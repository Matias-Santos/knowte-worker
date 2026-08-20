package com.knowtes.worker.voice;

import com.knowtes.worker.knowte.dto.ExistingKnowteSummary;
import com.knowtes.worker.knowte.dto.GeneratedKnowte;
import com.knowtes.worker.streaming.VoiceEventPublisher;
import org.springframework.core.task.TaskExecutor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.List;

@Service
public class VoiceProcessingService {

    private static final long STREAM_TIMEOUT_MILLIS = 60_000;

    private final TaskExecutor taskExecutor;

    public VoiceProcessingService(TaskExecutor taskExecutor) {
        this.taskExecutor = taskExecutor;
    }

    public SseEmitter process(MultipartFile audio, List<ExistingKnowteSummary> existingKnowtes) {
        var emitter = new SseEmitter(STREAM_TIMEOUT_MILLIS);
        var publisher = new VoiceEventPublisher(emitter);

        taskExecutor.execute(() -> processPlaceholder(audio, existingKnowtes, publisher));
        return emitter;
    }

    private void processPlaceholder(
            MultipartFile audio,
            List<ExistingKnowteSummary> existingKnowtes,
            VoiceEventPublisher publisher
    ) {
        try {
            var transcription = "Transcription provider pending for " + audio.getOriginalFilename();
            publisher.transcribed(transcription);

            var generatedText = "Knowte generation provider is not connected yet.";
            publisher.token(generatedText);

            var knowte = new GeneratedKnowte(
                    "Voice note received",
                    "The audio upload was validated and accepted for processing.",
                    generatedText,
                    "The SSE pipeline is working and ready for transcription and AI providers.",
                    0.0,
                    "No AI provider has evaluated this audio yet.",
                    "placeholder",
                    List.of()
            );
            publisher.result(knowte);
            publisher.complete();
        } catch (Exception exception) {
            publisher.error("Voice processing failed. Please try again.");
        }
    }
}
