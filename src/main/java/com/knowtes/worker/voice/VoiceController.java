package com.knowtes.worker.voice;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class VoiceController {

    private final AudioValidator audioValidator;
    private final ExistingKnowtesParser existingKnowtesParser;

    public VoiceController(AudioValidator audioValidator, ExistingKnowtesParser existingKnowtesParser) {
        this.audioValidator = audioValidator;
        this.existingKnowtesParser = existingKnowtesParser;
    }

    @PostMapping(
            path = "/voice/stream",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public VoiceUploadResponse acceptVoiceUpload(
            @RequestPart("audio") MultipartFile audio,
            @RequestPart(value = "knowtes", required = false) String rawKnowtes
    ) {
        audioValidator.validate(audio);
        var knowtes = existingKnowtesParser.parse(rawKnowtes);

        return new VoiceUploadResponse(
                "accepted",
                audio.getOriginalFilename(),
                audio.getContentType(),
                audio.getSize(),
                knowtes.size()
        );
    }
}
