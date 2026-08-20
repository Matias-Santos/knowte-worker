package com.knowtes.worker.knowte;

import com.knowtes.worker.knowte.dto.ExistingKnowteSummary;
import com.knowtes.worker.knowte.dto.GenerateKnowteRequest;
import com.knowtes.worker.knowte.dto.GeneratedKnowte;
import com.knowtes.worker.knowte.dto.KnowteLink;
import com.knowtes.worker.knowte.dto.LinkType;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class KnowteContractTests {

    private final JsonMapper jsonMapper = JsonMapper.builder().build();

    @Test
    void serializesGeneratedKnowteUsingTheExistingWorkerContract() throws Exception {
        var knowte = new GeneratedKnowte(
                "Dependency Injection",
                "Objects receive their dependencies.",
                "Expanded content",
                "Dependencies become replaceable.",
                0.85,
                "The transcription clearly states the concept.",
                "claude-sonnet-4-6",
                List.of(new KnowteLink("knowte-123", LinkType.SUPPORTS))
        );

        var json = jsonMapper.writeValueAsString(knowte);

        assertThat(json).contains("\"tl_dr\":\"Objects receive their dependencies.\"");
        assertThat(json).contains("\"type\":\"supports\"");
        assertThat(json).contains("\"source\":\"claude-sonnet-4-6\"");
    }

    @Test
    void generationRequestDefensivelyCopiesExistingKnowtes() {
        var existing = new ExistingKnowteSummary("knowte-123", "Existing", "Existing summary");
        var request = new GenerateKnowteRequest("Transcribed voice note", List.of(existing));

        assertThat(request.knowtes()).containsExactly(existing);
    }
}
