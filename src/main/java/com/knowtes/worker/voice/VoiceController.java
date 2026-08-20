package com.knowtes.worker.voice;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class VoiceController {

    private final AudioValidator audioValidator;
    private final ExistingKnowtesParser existingKnowtesParser;
    private final VoiceProcessingService voiceProcessingService;

    public VoiceController(
            AudioValidator audioValidator,
            ExistingKnowtesParser existingKnowtesParser,
            VoiceProcessingService voiceProcessingService
    ) {
        this.audioValidator = audioValidator;
        this.existingKnowtesParser = existingKnowtesParser;
        this.voiceProcessingService = voiceProcessingService;
    }

    @PostMapping(
            path = "/voice/stream",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.TEXT_EVENT_STREAM_VALUE
    )
    public SseEmitter streamVoiceProcessing(
            @RequestPart("audio") MultipartFile audio,
            @RequestPart(value = "knowtes", required = false) String rawKnowtes
    ) {
        audioValidator.validate(audio);
        var knowtes = existingKnowtesParser.parse(rawKnowtes);

        return voiceProcessingService.process(audio, knowtes);
    }
}
