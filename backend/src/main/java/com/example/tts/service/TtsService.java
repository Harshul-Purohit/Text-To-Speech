package com.example.tts.service;

import com.example.tts.dto.SpeechHistoryResponse;
import com.example.tts.dto.TtsRequest;
import com.example.tts.dto.TtsResponse;
import com.example.tts.model.SpeechRequest;
import com.example.tts.repository.SpeechRequestRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TtsService {

    private final SpeechRequestRepository speechRequestRepository;

    public TtsService(SpeechRequestRepository speechRequestRepository) {
        this.speechRequestRepository = speechRequestRepository;
    }

    public TtsResponse processTtsRequest(TtsRequest request) {
        int textLength = request.getText() != null ? request.getText().length() : 0;

        SpeechRequest speechRequest = new SpeechRequest(
                request.getText(),
                request.getLanguage(),
                request.getVoice(),
                LocalDateTime.now()
        );

        SpeechRequest savedRequest = speechRequestRepository.save(speechRequest);

        return new TtsResponse(
                "SUCCESS",
                "Speech request saved successfully",
                savedRequest.getId(),
                textLength,
                savedRequest.getLanguage(),
                savedRequest.getVoice(),
                savedRequest.getCreatedAt()
        );
    }

    public List<SpeechHistoryResponse> getSpeechHistory() {
        return speechRequestRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::toHistoryResponse)
                .toList();
    }

    private SpeechHistoryResponse toHistoryResponse(SpeechRequest entity) {
        return new SpeechHistoryResponse(
                entity.getId(),
                entity.getText(),
                entity.getLanguage(),
                entity.getVoice(),
                entity.getCreatedAt()
        );
    }
}
