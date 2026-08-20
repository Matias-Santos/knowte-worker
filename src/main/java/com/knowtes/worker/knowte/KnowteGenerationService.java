package com.knowtes.worker.knowte;

import com.knowtes.worker.knowte.dto.GenerateKnowteRequest;
import com.knowtes.worker.knowte.dto.GenerateKnowteResponse;
import org.springframework.stereotype.Service;

@Service
public class KnowteGenerationService {

    public GenerateKnowteResponse generate(GenerateKnowteRequest request) {
        return new GenerateKnowteResponse(
                request.jobId(),
                "Generated Knowte",
                "Temporary generated content for: " + request.sourceText(),
                "COMPLETED"
        );
    }
}