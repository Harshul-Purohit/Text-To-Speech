package com.example.tts.service;

import com.example.tts.dto.AudioFileResponse;
import com.example.tts.exception.AudioNotFoundException;
import com.example.tts.exception.AudioStorageException;
import com.example.tts.exception.InvalidAudioException;
import com.example.tts.model.AudioFile;
import com.example.tts.repository.AudioFileRepository;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AudioStorageService {

    private static final Map<String, String> ALLOWED_MIME_EXTENSIONS = Map.of(
            "audio/mpeg", ".mp3",
            "audio/mp3", ".mp3",
            "audio/wav", ".wav",
            "audio/x-wav", ".wav",
            "audio/ogg", ".ogg",
            "audio/webm", ".webm"
    );

    private final AudioFileRepository audioFileRepository;
    private final Path storageRoot;
    private final long maxFileSizeBytes;

    public AudioStorageService(
            AudioFileRepository audioFileRepository,
            @Value("${app.audio.storage-path:storage/audio}") String storagePath,
            @Value("${app.audio.max-file-size-bytes:10485760}") long maxFileSizeBytes) {
        this.audioFileRepository = audioFileRepository;
        this.storageRoot = Paths.get(storagePath).toAbsolutePath().normalize();
        this.maxFileSizeBytes = maxFileSizeBytes;
    }

    public AudioFileResponse saveAudio(String requestId, byte[] audioBytes, String contentType) {
        validateRequestId(requestId);
        validateAudioBytes(audioBytes);
        String normalizedMimeType = normalizeAndValidateMimeType(contentType);
        String extension = ALLOWED_MIME_EXTENSIONS.get(normalizedMimeType);

        String uniqueFileName = "audio-" + UUID.randomUUID() + extension;
        Path targetPath = resolveSafePath(uniqueFileName);

        try {
            Files.createDirectories(storageRoot);
            Files.write(targetPath, audioBytes, StandardOpenOption.CREATE_NEW);
        } catch (IOException ex) {
            throw new AudioStorageException("Failed to store audio file", ex);
        }

        AudioFile audioFile = new AudioFile(
                requestId,
                uniqueFileName,
                normalizedMimeType,
                audioBytes.length,
                targetPath.toString(),
                LocalDateTime.now()
        );

        try {
            AudioFile saved = audioFileRepository.save(audioFile);
            return toResponse(saved);
        } catch (RuntimeException ex) {
            deleteFileQuietly(targetPath);
            throw ex;
        }
    }

    public AudioFileResponse getAudioMetadata(String audioId) {
        AudioFile audioFile = findExistingAudioRecordAndFile(audioId).audioFile();
        return toResponse(audioFile);
    }

    public AudioContent loadAudioContent(String audioId) {
        VerifiedAudio verified = findExistingAudioRecordAndFile(audioId);
        try {
            byte[] bytes = Files.readAllBytes(verified.filePath());
            return new AudioContent(toResponse(verified.audioFile()), bytes);
        } catch (IOException ex) {
            throw new AudioStorageException("Failed to read audio file", ex);
        }
    }

    public void deleteAudio(String audioId) {
        AudioFile audioFile = audioFileRepository.findById(audioId)
                .orElseThrow(() -> new AudioNotFoundException("Audio file not found"));

        Path safePath = resolveSafePath(audioFile.getStoragePath());
        try {
            Files.deleteIfExists(safePath);
        } catch (IOException ex) {
            throw new AudioStorageException("Failed to delete audio file", ex);
        }
        audioFileRepository.delete(audioFile);
    }

    public Path resolveSafePath(String candidatePath) {
        if (candidatePath == null || candidatePath.isBlank()) {
            throw new InvalidAudioException("Invalid audio storage path");
        }
        Path resolved = storageRoot.resolve(candidatePath).toAbsolutePath().normalize();
        if (!resolved.startsWith(storageRoot)) {
            throw new InvalidAudioException("Invalid audio storage path");
        }
        return resolved;
    }

    public static AudioFileResponse toResponse(AudioFile entity) {
        return new AudioFileResponse(
                entity.getId(),
                entity.getRequestId(),
                entity.getFileName(),
                entity.getContentType(),
                entity.getFileSize(),
                entity.getCreatedAt()
        );
    }

    private VerifiedAudio findExistingAudioRecordAndFile(String audioId) {
        AudioFile audioFile = audioFileRepository.findById(audioId)
                .orElseThrow(() -> new AudioNotFoundException("Audio file not found"));

        Path safePath = resolveSafePath(audioFile.getStoragePath());
        if (!Files.exists(safePath) || !Files.isRegularFile(safePath)) {
            throw new AudioNotFoundException("Audio file is missing from storage");
        }
        return new VerifiedAudio(audioFile, safePath);
    }

    private void validateRequestId(String requestId) {
        if (requestId == null || requestId.isBlank()) {
            throw new InvalidAudioException("Speech request ID must not be blank");
        }
    }

    private void validateAudioBytes(byte[] audioBytes) {
        if (audioBytes == null || audioBytes.length == 0) {
            throw new InvalidAudioException("Audio content must not be empty");
        }
        if (audioBytes.length > maxFileSizeBytes) {
            throw new InvalidAudioException(
                    "Audio file exceeds maximum allowed size of " + maxFileSizeBytes + " bytes");
        }
    }

    private String normalizeAndValidateMimeType(String contentType) {
        if (contentType == null || contentType.isBlank()) {
            throw new InvalidAudioException("Audio content type must not be blank");
        }
        String normalized = contentType.trim().toLowerCase(Locale.ROOT);
        if (!ALLOWED_MIME_EXTENSIONS.containsKey(normalized)) {
            throw new InvalidAudioException("Unsupported audio MIME type: " + normalized);
        }
        return normalized;
    }

    private void deleteFileQuietly(Path path) {
        try {
            Files.deleteIfExists(path);
        } catch (IOException ignored) {
            // Best-effort cleanup when DB persistence fails
        }
    }

    public record AudioContent(AudioFileResponse metadata, byte[] bytes) {
    }

    private record VerifiedAudio(AudioFile audioFile, Path filePath) {
    }
}
