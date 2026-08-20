package com.knowtes.worker.knowte;

import com.knowtes.worker.knowte.dto.GenerateKnowteRequest;
import com.knowtes.worker.knowte.dto.GenerateKnowteResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/knowtes")
public class KnowteController {

    private final KnowteGenerationService generationService;

    public KnowteController(KnowteGenerationService generationService) {
        this.generationService = generationService;
    }

    @PostMapping("/generate")
    @ResponseStatus(HttpStatus.CREATED)
    public GenerateKnowteResponse generate(
            @Valid @RequestBody GenerateKnowteRequest request
    ) {
        return generationService.generate(request);
    }
}