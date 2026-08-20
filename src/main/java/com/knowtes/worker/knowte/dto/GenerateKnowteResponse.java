package com.knowtes.worker.knowte.dto;

public record GenerateKnowteResponse(
        String type,
        GeneratedKnowte knowte
) {
    public static GenerateKnowteResponse result(GeneratedKnowte knowte) {
        return new GenerateKnowteResponse("result", knowte);
    }
}
