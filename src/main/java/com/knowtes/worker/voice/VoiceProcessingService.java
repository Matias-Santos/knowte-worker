package com.knowtes.worker.voice;

import com.knowtes.worker.knowte.dto.ExistingKnowteSummary;
import com.knowtes.worker.knowte.dto.GeneratedKnowte;
import com.knowtes.worker.jobs.KnowteGenerationJob;
import com.knowtes.worker.jobs.KnowteJobPublisher;
import com.knowtes.worker.streaming.VoiceEventPublisher;
import com.knowtes.worker.transcription.AudioTranscriber;
import com.knowtes.worker.transcription.TranscriptionRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.task.TaskExecutor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.List;

@Service
public class VoiceProcessingService {

    private static final Logger LOGGER = LoggerFactory.getLogger(VoiceProcessingService.class);
    private static final long STREAM_TIMEOUT_MILLIS = 5 * 60_000;

    private final TaskExecutor taskExecutor;
    private final AudioTranscriber audioTranscriber;
    private final KnowteJobPublisher jobPublisher;

    public VoiceProcessingService(
            TaskExecutor taskExecutor,
            AudioTranscriber audioTranscriber,
            KnowteJobPublisher jobPublisher
    ) {
        this.taskExecutor = taskExecutor;
        this.audioTranscriber = audioTranscriber;
        this.jobPublisher = jobPublisher;
    }

    public SseEmitter process(MultipartFile audio, List<ExistingKnowteSummary> existingKnowtes) {
        var emitter = new SseEmitter(STREAM_TIMEOUT_MILLIS);
        var publisher = new VoiceEventPublisher(emitter);

        taskExecutor.execute(() -> processVoice(audio, existingKnowtes, publisher));
        return emitter;
    }

    private void processVoice(
            MultipartFile audio,
            List<ExistingKnowteSummary> existingKnowtes,
            VoiceEventPublisher publisher
    ) {
        try {
            var transcription = audioTranscriber.transcribe(new TranscriptionRequest(
                    audio.getOriginalFilename(),
                    audio.getContentType(),
                    audio.getBytes()
            ));
            publisher.transcribed(transcription.text());
            jobPublisher.publish(KnowteGenerationJob.create(transcription.text(), existingKnowtes));

            var generatedText = "Knowte generation provider is not connected yet.";
            publisher.token(generatedText);

            var knowte = new GeneratedKnowte(
                    "Voice note received",
                    "The audio upload was validated and accepted for processing.",
                    generatedText,
                    "The SSE pipeline is working and ready for transcription and AI providers.",
                    0.0,
                    "No AI provider has evaluated this audio yet.",
                    transcription.provider(),
                    List.of()
            );
            publisher.result(knowte);
            publisher.complete();
        } catch (Exception exception) {
            LOGGER.error("Voice processing failed for file {}", audio.getOriginalFilename(), exception);
            publisher.error("Voice processing failed. Please try again.");
        }
    }
}
