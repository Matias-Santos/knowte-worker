package com.knowtes.worker.knowte.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record GeneratedKnowte(
        String title,
        @JsonProperty("tl_dr") String tlDr,
        String content,
        String insight,
        double confidence,
        String reasoning,
        String source,
        List<KnowteLink> links
) {
    public GeneratedKnowte {
        links = links == null ? List.of() : List.copyOf(links);
    }
}
