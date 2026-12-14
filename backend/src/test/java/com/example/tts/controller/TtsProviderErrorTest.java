package com.example.tts.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.tts.exception.TtsProviderException;
import com.example.tts.model.SpeechRequest;
import com.example.tts.provider.TtsProvider;
import com.example.tts.repository.AudioFileRepository;
import com.example.tts.repository.SpeechRequestRepository;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class TtsProviderErrorTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SpeechRequestRepository speechRequestRepository;

    @MockitoBean
    private AudioFileRepository audioFileRepository;

    @MockitoBean
    private TtsProvider ttsProvider;

    @Test
    void providerErrorReturnsBadGateway() throws Exception {
        SpeechRequest saved = new SpeechRequest(
                "Hello world",
                "en-US",
                "en-US-Standard-A",
                LocalDateTime.of(2026, 12, 15, 10, 30, 0)
        );
        saved.setId("req-1");

        when(speechRequestRepository.save(any(SpeechRequest.class))).thenReturn(saved);
        when(ttsProvider.generateSpeech(anyString(), anyString(), anyString()))
                .thenThrow(new TtsProviderException("Upstream TTS provider is unavailable"));

        String requestBody = """
                {
                  "text": "Hello world",
                  "language": "en-US",
                  "voice": "en-US-Standard-A"
                }
                """;

        mockMvc.perform(post("/api/tts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadGateway())
                .andExpect(jsonPath("$.status").value("ERROR"))
                .andExpect(jsonPath("$.message").value("Upstream TTS provider is unavailable"));
    }
}
