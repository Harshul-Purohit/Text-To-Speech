package com.example.tts.controller;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.tts.model.AudioFile;
import com.example.tts.repository.AudioFileRepository;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.Optional;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class AudioControllerTest {

    @TempDir
    static Path tempAudioDir;

    @DynamicPropertySource
    static void registerStorageProperties(DynamicPropertyRegistry registry) {
        registry.add("app.audio.storage-path", () -> tempAudioDir.toString());
    }

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AudioFileRepository audioFileRepository;

    @Test
    void getAudioMetadataReturnsMetadataWithoutStoragePath() throws Exception {
        Path filePath = tempAudioDir.resolve("audio-meta.mp3");
        Files.write(filePath, new byte[]{1, 2, 3, 4});

        AudioFile audioFile = new AudioFile(
                "req-100",
                "audio-meta.mp3",
                "audio/mpeg",
                4L,
                filePath.toString(),
                LocalDateTime.of(2026, 12, 15, 12, 0, 0)
        );
        audioFile.setId("audio-100");
        when(audioFileRepository.findById("audio-100")).thenReturn(Optional.of(audioFile));

        mockMvc.perform(get("/api/audio/audio-100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("audio-100"))
                .andExpect(jsonPath("$.requestId").value("req-100"))
                .andExpect(jsonPath("$.fileName").value("audio-meta.mp3"))
                .andExpect(jsonPath("$.contentType").value("audio/mpeg"))
                .andExpect(jsonPath("$.fileSize").value(4))
                .andExpect(jsonPath("$.storagePath").doesNotExist());
    }

    @Test
    void playAudioReturnsInlineAudioBytesAndContentType() throws Exception {
        byte[] bytes = new byte[]{11, 22, 33, 44};
        Path filePath = tempAudioDir.resolve("audio-play.mp3");
        Files.write(filePath, bytes);

        AudioFile audioFile = new AudioFile(
                "req-101",
                "audio-play.mp3",
                "audio/mpeg",
                bytes.length,
                filePath.toString(),
                LocalDateTime.of(2026, 12, 15, 12, 0, 0)
        );
        audioFile.setId("audio-101");
        when(audioFileRepository.findById("audio-101")).thenReturn(Optional.of(audioFile));

        mockMvc.perform(get("/api/audio/audio-101/play"))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, "audio/mpeg"))
                .andExpect(header().string(
                        HttpHeaders.CONTENT_DISPOSITION,
                        Matchers.containsString("inline; filename=\"audio-play.mp3\"")))
                .andExpect(content().bytes(bytes));
    }

    @Test
    void downloadAudioReturnsAttachmentHeadersAndBytes() throws Exception {
        byte[] bytes = new byte[]{55, 66, 77};
        Path filePath = tempAudioDir.resolve("audio-dl.wav");
        Files.write(filePath, bytes);

        AudioFile audioFile = new AudioFile(
                "req-102",
                "audio-dl.wav",
                "audio/wav",
                bytes.length,
                filePath.toString(),
                LocalDateTime.of(2026, 12, 15, 12, 0, 0)
        );
        audioFile.setId("audio-102");
        when(audioFileRepository.findById("audio-102")).thenReturn(Optional.of(audioFile));

        mockMvc.perform(get("/api/audio/audio-102/download"))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, "audio/wav"))
                .andExpect(header().string(
                        HttpHeaders.CONTENT_DISPOSITION,
                        Matchers.containsString("attachment; filename=\"audio-dl.wav\"")))
                .andExpect(content().bytes(bytes));
    }

    @Test
    void missingAudioRecordReturnsNotFound() throws Exception {
        when(audioFileRepository.findById("does-not-exist")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/audio/does-not-exist"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value("ERROR"))
                .andExpect(jsonPath("$.message").value("Audio file not found"));
    }

    @Test
    void missingPhysicalFileReturnsNotFound() throws Exception {
        Path missingPath = tempAudioDir.resolve("missing-on-disk.mp3");
        AudioFile audioFile = new AudioFile(
                "req-103",
                "missing-on-disk.mp3",
                "audio/mpeg",
                10L,
                missingPath.toString(),
                LocalDateTime.now()
        );
        audioFile.setId("audio-103");
        when(audioFileRepository.findById("audio-103")).thenReturn(Optional.of(audioFile));

        mockMvc.perform(get("/api/audio/audio-103/play"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value("ERROR"))
                .andExpect(jsonPath("$.message").value("Audio file is missing from storage"));
    }

    @Test
    void deleteAudioRemovesPhysicalFileAndMongoMetadata() throws Exception {
        Path filePath = tempAudioDir.resolve("audio-delete.mp3");
        Files.write(filePath, new byte[]{1, 2});

        AudioFile audioFile = new AudioFile(
                "req-104",
                "audio-delete.mp3",
                "audio/mpeg",
                2L,
                filePath.toString(),
                LocalDateTime.now()
        );
        audioFile.setId("audio-104");
        when(audioFileRepository.findById("audio-104")).thenReturn(Optional.of(audioFile));

        mockMvc.perform(delete("/api/audio/audio-104"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SUCCESS"))
                .andExpect(jsonPath("$.id").value("audio-104"));

        assertFalse(Files.exists(filePath));
        verify(audioFileRepository).delete(audioFile);
    }

    @Test
    void pathTraversalInStoredPathReturnsBadRequest() throws Exception {
        AudioFile tampered = new AudioFile(
                "req-bad",
                "bad.mp3",
                "audio/mpeg",
                5L,
                "../../etc/passwd",
                LocalDateTime.now()
        );
        tampered.setId("audio-bad");
        when(audioFileRepository.findById("audio-bad")).thenReturn(Optional.of(tampered));

        mockMvc.perform(get("/api/audio/audio-bad/download"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("ERROR"))
                .andExpect(jsonPath("$.message").value("Invalid audio storage path"));
    }
}
