package com.example.tts.service;

import com.example.tts.dto.SpeechHistoryResponse;
import com.example.tts.dto.TtsRequest;
import com.example.tts.dto.TtsResponse;
import com.example.tts.model.SpeechRequest;
import com.example.tts.provider.TtsProvider;
import com.example.tts.provider.TtsProviderResult;
import com.example.tts.repository.SpeechRequestRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TtsService {

    private final SpeechRequestRepository speechRequestRepository;
    private final TtsProvider ttsProvider;

    public TtsService(
            SpeechRequestRepository speechRequestRepository,
            TtsProvider ttsProvider) {
        this.speechRequestRepository = speechRequestRepository;
        this.ttsProvider = ttsProvider;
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

        TtsProviderResult providerResult = ttsProvider.generateSpeech(
                savedRequest.getText(),
                savedRequest.getLanguage(),
                savedRequest.getVoice()
        );

        String overallStatus = providerResult.isAudioGenerated() ? "SUCCESS" : "REQUEST_SAVED";
        String responseMessage = providerResult.isAudioGenerated()
                ? "Speech generated and request saved successfully"
                : "Speech request saved successfully, but " + providerResult.getMessage();

        return new TtsResponse(
                overallStatus,
                responseMessage,
                savedRequest.getId(),
                "SAVED",
                providerResult.getAudioStatus(),
                providerResult.isAudioGenerated(),
                providerResult.getProviderName(),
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
