package com.knowtes.worker.knowte;

import com.knowtes.worker.knowte.dto.GenerateKnowteRequest;
import com.knowtes.worker.knowte.dto.GenerateKnowteResponse;
import com.knowtes.worker.knowte.dto.GeneratedKnowte;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KnowteGenerationService {

    public GenerateKnowteResponse generate(GenerateKnowteRequest request) {
        var knowte = new GeneratedKnowte(
                "Generated Knowte",
                "A temporary summary generated from the supplied transcription.",
                "Temporary generated content for: " + request.sourceText(),
                "This placeholder will be replaced by the Anthropic integration.",
                0.7,
                "A fixed confidence is used until AI generation is connected.",
                "placeholder",
                List.of()
        );

        return GenerateKnowteResponse.result(knowte);
    }
}
