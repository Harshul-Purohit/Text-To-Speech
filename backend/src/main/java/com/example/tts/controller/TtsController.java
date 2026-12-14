package com.example.tts.controller;

import com.example.tts.dto.SpeechHistoryResponse;
import com.example.tts.dto.TtsRequest;
import com.example.tts.dto.TtsResponse;
import com.example.tts.service.TtsService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TtsController {

    private final TtsService ttsService;

    public TtsController(TtsService ttsService) {
        this.ttsService = ttsService;
    }

    @PostMapping("/tts")
    public ResponseEntity<TtsResponse> generateSpeech(@Valid @RequestBody TtsRequest request) {
        TtsResponse response = ttsService.processTtsRequest(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/tts/history")
    public ResponseEntity<List<SpeechHistoryResponse>> getSpeechHistory() {
        return ResponseEntity.ok(ttsService.getSpeechHistory());
    }
}
