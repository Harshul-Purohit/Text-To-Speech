package com.example.tts.service;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.example.tts.dto.AudioFileResponse;
import com.example.tts.exception.AudioNotFoundException;
import com.example.tts.exception.InvalidAudioException;
import com.example.tts.model.AudioFile;
import com.example.tts.repository.AudioFileRepository;
import com.example.tts.service.AudioStorageService.AudioContent;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.ArgumentCaptor;

class AudioStorageServiceTest {

    @TempDir
    Path tempDir;

    private AudioFileRepository audioFileRepository;
    private Path nestedStorageDir;
    private AudioStorageService audioStorageService;

    @BeforeEach
    void setUp() {
        audioFileRepository = mock(AudioFileRepository.class);
        nestedStorageDir = tempDir.resolve("nested/audio");
        audioStorageService = new AudioStorageService(
                audioFileRepository,
                nestedStorageDir.toString(),
                1024L
        );
    }

    @Test
    void saveAudioCreatesStorageDirectoryAndWritesUniqueFile() throws Exception {
        byte[] audioBytes = new byte[]{1, 2, 3, 4, 5};
        when(audioFileRepository.save(any(AudioFile.class))).thenAnswer(inv -> {
            AudioFile file = inv.getArgument(0);
            file.setId("audio-1");
            return file;
        });

        assertFalse(Files.exists(nestedStorageDir));

        AudioFileResponse first = audioStorageService.saveAudio("req-1", audioBytes, "audio/mpeg");
        AudioFileResponse second = audioStorageService.saveAudio("req-1", audioBytes, "audio/mpeg");

        assertTrue(Files.isDirectory(nestedStorageDir));
        assertNotEquals(first.getFileName(), second.getFileName());
        assertTrue(first.getFileName().endsWith(".mp3"));
        assertArrayEquals(audioBytes, Files.readAllBytes(nestedStorageDir.resolve(first.getFileName())));
    }

    @Test
    void saveAudioPersistsMetadataInRepository() {
        byte[] audioBytes = new byte[]{10, 20, 30};
        when(audioFileRepository.save(any(AudioFile.class))).thenAnswer(inv -> {
            AudioFile file = inv.getArgument(0);
            file.setId("audio-meta-1");
            return file;
        });

        AudioFileResponse response = audioStorageService.saveAudio("req-99", audioBytes, "audio/wav");

        ArgumentCaptor<AudioFile> captor = ArgumentCaptor.forClass(AudioFile.class);
        verify(audioFileRepository).save(captor.capture());
        AudioFile savedEntity = captor.getValue();

        assertEquals("req-99", savedEntity.getRequestId());
        assertEquals("audio/wav", savedEntity.getContentType());
        assertEquals(3L, savedEntity.getFileSize());
        assertTrue(savedEntity.getFileName().endsWith(".wav"));
        assertNotNull(savedEntity.getCreatedAt());
        assertTrue(savedEntity.getStoragePath().startsWith(nestedStorageDir.toAbsolutePath().normalize().toString()));
        assertEquals("audio-meta-1", response.getId());
    }

    @Test
    void saveAudioRejectsInvalidMimeType() {
        byte[] bytes = new byte[]{1, 2, 3};

        assertThrows(
                InvalidAudioException.class,
                () -> audioStorageService.saveAudio("req-1", bytes, "text/plain")
        );
        verifyNoInteractions(audioFileRepository);
    }

    @Test
    void saveAudioRejectsOversizedAudioFile() {
        byte[] oversized = new byte[1025];

        assertThrows(
                InvalidAudioException.class,
                () -> audioStorageService.saveAudio("req-1", oversized, "audio/mpeg")
        );
        verifyNoInteractions(audioFileRepository);
    }

    @Test
    void getMetadataThrowsWhenRecordMissing() {
        when(audioFileRepository.findById("missing-id")).thenReturn(Optional.empty());

        assertThrows(
                AudioNotFoundException.class,
                () -> audioStorageService.getAudioMetadata("missing-id")
        );
    }

    @Test
    void loadAudioThrowsWhenPhysicalFileMissing() {
        Path missingPath = nestedStorageDir.resolve("missing.mp3");
        AudioFile entity = new AudioFile(
                "req-1",
                "missing.mp3",
                "audio/mpeg",
                4L,
                missingPath.toString(),
                LocalDateTime.now()
        );
        entity.setId("audio-missing-file");
        when(audioFileRepository.findById("audio-missing-file")).thenReturn(Optional.of(entity));

        assertThrows(
                AudioNotFoundException.class,
                () -> audioStorageService.loadAudioContent("audio-missing-file")
        );
    }

    @Test
    void deleteAudioRemovesPhysicalFileAndMetadata() throws Exception {
        Files.createDirectories(nestedStorageDir);
        Path stored = nestedStorageDir.resolve("delete-me.mp3");
        Files.write(stored, new byte[]{7, 8, 9});

        AudioFile entity = new AudioFile(
                "req-2",
                "delete-me.mp3",
                "audio/mpeg",
                3L,
                stored.toString(),
                LocalDateTime.now()
        );
        entity.setId("audio-del");
        when(audioFileRepository.findById("audio-del")).thenReturn(Optional.of(entity));

        audioStorageService.deleteAudio("audio-del");

        assertFalse(Files.exists(stored));
        verify(audioFileRepository).delete(entity);
    }

    @Test
    void loadAudioReadsStoredBytes() throws Exception {
        Files.createDirectories(nestedStorageDir);
        Path stored = nestedStorageDir.resolve("sample.mp3");
        byte[] expected = new byte[]{4, 5, 6, 7};
        Files.write(stored, expected);

        AudioFile entity = new AudioFile(
                "req-3",
                "sample.mp3",
                "audio/mpeg",
                expected.length,
                stored.toString(),
                LocalDateTime.now()
        );
        entity.setId("audio-ok");
        when(audioFileRepository.findById("audio-ok")).thenReturn(Optional.of(entity));

        AudioContent content = audioStorageService.loadAudioContent("audio-ok");

        assertArrayEquals(expected, content.bytes());
        assertEquals("sample.mp3", content.metadata().getFileName());
    }

    @Test
    void resolveSafePathBlocksPathTraversal() {
        assertThrows(
                InvalidAudioException.class,
                () -> audioStorageService.resolveSafePath("../../outside.mp3")
        );
        assertThrows(
                InvalidAudioException.class,
                () -> audioStorageService.resolveSafePath("../secret.txt")
        );
    }
}
