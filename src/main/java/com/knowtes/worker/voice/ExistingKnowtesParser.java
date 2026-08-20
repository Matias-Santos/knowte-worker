package com.knowtes.worker.voice;

import com.knowtes.worker.knowte.dto.ExistingKnowteSummary;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@Component
public class ExistingKnowtesParser {

    static final int MAX_CONTEXT_CHARACTERS = 250_000;
    static final int MAX_KNOWTES = 500;

    private static final TypeReference<List<ExistingKnowteSummary>> KNOWTE_LIST = new TypeReference<>() {
    };

    private final JsonMapper jsonMapper;

    public ExistingKnowtesParser(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    public List<ExistingKnowteSummary> parse(String rawKnowtes) {
        if (rawKnowtes == null || rawKnowtes.isBlank()) {
            return List.of();
        }

        if (rawKnowtes.length() > MAX_CONTEXT_CHARACTERS) {
            throw badRequest("Knowte context is too large.");
        }

        try {
            var normalizedKnowtes = rawKnowtes.charAt(0) == '\uFEFF'
                    ? rawKnowtes.substring(1)
                    : rawKnowtes;
            var knowtes = jsonMapper.readValue(normalizedKnowtes, KNOWTE_LIST);
            return List.copyOf(knowtes.subList(0, Math.min(knowtes.size(), MAX_KNOWTES)));
        } catch (Exception exception) {
            throw badRequest("Knowte context must be a valid JSON array.");
        }
    }

    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
