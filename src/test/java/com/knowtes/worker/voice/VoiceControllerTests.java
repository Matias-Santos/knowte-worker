package com.knowtes.worker.voice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class VoiceControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void acceptsAudioAndExistingKnowtesAsMultipartFormData() throws Exception {
        var audio = new MockMultipartFile("audio", "note.webm", "audio/webm", new byte[]{1, 2, 3});
        var knowtes = new MockMultipartFile(
                "knowtes",
                "",
                "text/plain",
                "[{\"id\":\"knowte-123\",\"title\":\"Existing\",\"tl_dr\":\"Summary\"}]"
                        .getBytes(StandardCharsets.UTF_8)
        );

        mockMvc.perform(multipart("/voice/stream").file(audio).file(knowtes))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("accepted"))
                .andExpect(jsonPath("$.filename").value("note.webm"))
                .andExpect(jsonPath("$.existingKnowteCount").value(1));
    }

    @Test
    void rejectsUnsupportedAudioAtTheHttpBoundary() throws Exception {
        var audio = new MockMultipartFile("audio", "note.txt", "text/plain", new byte[]{1});

        mockMvc.perform(multipart("/voice/stream").file(audio))
                .andExpect(status().isBadRequest());
    }
}
