package com.example.tts.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class TtsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void validRequestReturnsSuccess() throws Exception {
        String requestBody = """
                {
                  "text": "Hello, welcome to my Text-to-Speech application.",
                  "language": "en-US",
                  "voice": "en-US-Standard-A"
                }
                """;

        mockMvc.perform(post("/api/tts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SUCCESS"))
                .andExpect(jsonPath("$.message").value("Text request received successfully"))
                .andExpect(jsonPath("$.textLength").value(48))
                .andExpect(jsonPath("$.language").value("en-US"))
                .andExpect(jsonPath("$.voice").value("en-US-Standard-A"));
    }

    @Test
    void emptyTextReturnsBadRequest() throws Exception {
        String requestBody = """
                {
                  "text": "",
                  "language": "en-US",
                  "voice": "en-US-Standard-A"
                }
                """;

        mockMvc.perform(post("/api/tts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("ERROR"))
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.text").value("Text must not be blank"));
    }

    @Test
    void missingTextReturnsBadRequest() throws Exception {
        String requestBody = """
                {
                  "language": "en-US",
                  "voice": "en-US-Standard-A"
                }
                """;

        mockMvc.perform(post("/api/tts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("ERROR"))
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.text").value("Text must not be blank"));
    }

    @Test
    void emptyLanguageReturnsBadRequest() throws Exception {
        String requestBody = """
                {
                  "text": "Hello world",
                  "language": "",
                  "voice": "en-US-Standard-A"
                }
                """;

        mockMvc.perform(post("/api/tts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("ERROR"))
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.language").value("Language must not be blank"));
    }

    @Test
    void emptyVoiceReturnsBadRequest() throws Exception {
        String requestBody = """
                {
                  "text": "Hello world",
                  "language": "en-US",
                  "voice": ""
                }
                """;

        mockMvc.perform(post("/api/tts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("ERROR"))
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.voice").value("Voice must not be blank"));
    }

    @Test
    void invalidJsonReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/tts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ invalid json"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("ERROR"))
                .andExpect(jsonPath("$.message").value("Invalid JSON request body"));
    }
}
