package com.knowtes.worker.voice;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.Set;

@Component
public class AudioValidator {

    static final long MAX_AUDIO_SIZE_BYTES = 25L * 1024 * 1024;

    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of(
            "audio/mpeg",
            "audio/mp4",
            "audio/wav",
            "audio/x-wav",
            "audio/webm",
            "audio/ogg",
            "audio/aac"
    );

    public void validate(MultipartFile audio) {
        if (audio == null || audio.isEmpty()) {
            throw badRequest("An audio file is required.");
        }

        if (audio.getSize() > MAX_AUDIO_SIZE_BYTES) {
            throw badRequest("Audio file exceeds the 25 MB limit.");
        }

        var contentType = audio.getContentType();
        if (contentType != null && !contentType.isBlank() && !ALLOWED_CONTENT_TYPES.contains(contentType)) {
            throw badRequest("Unsupported audio type.");
        }
    }

    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
