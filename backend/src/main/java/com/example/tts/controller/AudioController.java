package com.example.tts.controller;

import com.example.tts.dto.AudioFileResponse;
import com.example.tts.service.AudioStorageService;
import com.example.tts.service.AudioStorageService.AudioContent;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/audio")
public class AudioController {

    private final AudioStorageService audioStorageService;

    public AudioController(AudioStorageService audioStorageService) {
        this.audioStorageService = audioStorageService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<AudioFileResponse> getAudioMetadata(@PathVariable String id) {
        return ResponseEntity.ok(audioStorageService.getAudioMetadata(id));
    }

    @GetMapping("/{id}/play")
    public ResponseEntity<byte[]> playAudio(@PathVariable String id) {
        return buildAudioResponse(id, false);
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<byte[]> downloadAudio(@PathVariable String id) {
        return buildAudioResponse(id, true);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteAudio(@PathVariable String id) {
        audioStorageService.deleteAudio(id);
        Map<String, String> response = new LinkedHashMap<>();
        response.put("status", "SUCCESS");
        response.put("message", "Audio file deleted successfully");
        response.put("id", id);
        return ResponseEntity.ok(response);
    }

    private ResponseEntity<byte[]> buildAudioResponse(String id, boolean attachment) {
        AudioContent content = audioStorageService.loadAudioContent(id);
        AudioFileResponse metadata = content.metadata();

        ContentDisposition disposition = (attachment
                ? ContentDisposition.attachment()
                : ContentDisposition.inline())
                .filename(metadata.getFileName())
                .build();

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(metadata.getContentType()))
                .contentLength(content.bytes().length)
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition.toString())
                .body(content.bytes());
    }
}
