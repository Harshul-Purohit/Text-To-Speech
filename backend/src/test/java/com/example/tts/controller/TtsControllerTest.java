package com.example.tts.controller;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.tts.model.AudioFile;
import com.example.tts.model.SpeechRequest;
import com.example.tts.provider.MockTtsProvider;
import com.example.tts.provider.TtsProvider;
import com.example.tts.repository.AudioFileRepository;
import com.example.tts.repository.SpeechRequestRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class TtsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TtsProvider ttsProvider;

    @MockitoBean
    private SpeechRequestRepository speechRequestRepository;

    @MockitoBean
    private AudioFileRepository audioFileRepository;

    @Test
    void defaultProviderBeanIsMockTtsProvider() {
        assertInstanceOf(MockTtsProvider.class, ttsProvider);
    }

    @Test
    void validRequestSavesDocumentAndReportsMockAudioNotImplemented() throws Exception {
        LocalDateTime now = LocalDateTime.of(2026, 12, 15, 10, 30, 0);
        SpeechRequest saved = new SpeechRequest(
                "Hello, welcome to my Text-to-Speech application.",
                "en-US",
                "en-US-Standard-A",
                now
        );
        saved.setId("675abc1234567890abcdef12");

        when(speechRequestRepository.save(any(SpeechRequest.class))).thenReturn(saved);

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
                .andExpect(jsonPath("$.status").value("REQUEST_SAVED"))
                .andExpect(jsonPath("$.message").value(
                        "Speech request saved successfully, but audio generation is disabled and not implemented yet (mock provider active)"))
                .andExpect(jsonPath("$.requestId").value("675abc1234567890abcdef12"))
                .andExpect(jsonPath("$.requestStatus").value("SAVED"))
                .andExpect(jsonPath("$.audioStatus").value("NOT_IMPLEMENTED"))
                .andExpect(jsonPath("$.audioGenerated").value(false))
                .andExpect(jsonPath("$.provider").value("MOCK"))
                .andExpect(jsonPath("$.textLength").value(48))
                .andExpect(jsonPath("$.language").value("en-US"))
                .andExpect(jsonPath("$.voice").value("en-US-Standard-A"))
                .andExpect(jsonPath("$.createdAt").value("2026-12-15T10:30:00"));

        verify(speechRequestRepository).save(any(SpeechRequest.class));
    }

    @Test
    void emptyTextReturnsBadRequestAndDoesNotSave() throws Exception {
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

        verifyNoInteractions(speechRequestRepository);
    }

    @Test
    void missingTextReturnsBadRequestAndDoesNotSave() throws Exception {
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

        verifyNoInteractions(speechRequestRepository);
    }

    @Test
    void emptyLanguageReturnsBadRequestAndDoesNotSave() throws Exception {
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

        verifyNoInteractions(speechRequestRepository);
    }

    @Test
    void emptyVoiceReturnsBadRequestAndDoesNotSave() throws Exception {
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

        verifyNoInteractions(speechRequestRepository);
    }

    @Test
    void invalidJsonReturnsBadRequestAndDoesNotSave() throws Exception {
        mockMvc.perform(post("/api/tts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ invalid json"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("ERROR"))
                .andExpect(jsonPath("$.message").value("Invalid JSON request body"));

        verifyNoInteractions(speechRequestRepository);
    }

    @Test
    void databaseConnectionFailureReturnsServiceUnavailable() throws Exception {
        when(speechRequestRepository.save(any(SpeechRequest.class)))
                .thenThrow(new DataAccessResourceFailureException("MongoDB connection refused"));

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
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.status").value("ERROR"))
                .andExpect(jsonPath("$.message").value("Database service is temporarily unavailable"));
    }

    @Test
    void getHistoryReturnsSavedRequestsNewestFirst() throws Exception {
        SpeechRequest newer = new SpeechRequest(
                "Second request",
                "hi-IN",
                "hi-IN-SwaraNeural",
                LocalDateTime.of(2026, 12, 15, 11, 0, 0)
        );
        newer.setId("id-2");

        SpeechRequest older = new SpeechRequest(
                "First request",
                "en-US",
                "en-US-Standard-A",
                LocalDateTime.of(2026, 12, 15, 10, 30, 0)
        );
        older.setId("id-1");

        AudioFile newerAudio = new AudioFile(
                "id-2",
                "audio-id-2.mp3",
                "audio/mpeg",
                256L,
                "storage/audio/audio-id-2.mp3",
                LocalDateTime.of(2026, 12, 15, 11, 0, 1)
        );
        newerAudio.setId("audio-2");

        when(speechRequestRepository.findAllByOrderByCreatedAtDesc())
                .thenReturn(List.of(newer, older));
        when(audioFileRepository.findByRequestIdIn(List.of("id-2", "id-1")))
                .thenReturn(List.of(newerAudio));

        mockMvc.perform(get("/api/tts/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].requestId").value("id-2"))
                .andExpect(jsonPath("$[0].text").value("Second request"))
                .andExpect(jsonPath("$[0].audioFile.id").value("audio-2"))
                .andExpect(jsonPath("$[0].audioFile.fileName").value("audio-id-2.mp3"))
                .andExpect(jsonPath("$[0].audioFile.storagePath").doesNotExist())
                .andExpect(jsonPath("$[1].requestId").value("id-1"))
                .andExpect(jsonPath("$[1].audioFile").doesNotExist());
    }

    @Test
    void getHistoryReturnsEmptyArrayWhenNoRecordsExist() throws Exception {
        when(speechRequestRepository.findAllByOrderByCreatedAtDesc())
                .thenReturn(List.of());

        mockMvc.perform(get("/api/tts/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }
}
