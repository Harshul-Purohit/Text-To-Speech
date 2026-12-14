package com.example.tts.service;

import com.example.tts.dto.AudioFileResponse;
import com.example.tts.dto.SpeechHistoryResponse;
import com.example.tts.dto.TtsRequest;
import com.example.tts.dto.TtsResponse;
import com.example.tts.model.AudioFile;
import com.example.tts.model.SpeechRequest;
import com.example.tts.provider.TtsProvider;
import com.example.tts.provider.TtsProviderResult;
import com.example.tts.repository.AudioFileRepository;
import com.example.tts.repository.SpeechRequestRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class TtsService {

    private final SpeechRequestRepository speechRequestRepository;
    private final AudioFileRepository audioFileRepository;
    private final TtsProvider ttsProvider;

    public TtsService(
            SpeechRequestRepository speechRequestRepository,
            AudioFileRepository audioFileRepository,
            TtsProvider ttsProvider) {
        this.speechRequestRepository = speechRequestRepository;
        this.audioFileRepository = audioFileRepository;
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
        List<SpeechRequest> requests = speechRequestRepository.findAllByOrderByCreatedAtDesc();
        if (requests.isEmpty()) {
            return List.of();
        }

        List<String> requestIds = requests.stream()
                .map(SpeechRequest::getId)
                .toList();

        Map<String, AudioFileResponse> audioByRequestId = audioFileRepository
                .findByRequestIdIn(requestIds)
                .stream()
                .collect(Collectors.toMap(
                        AudioFile::getRequestId,
                        AudioStorageService::toResponse,
                        (existing, duplicate) -> existing
                ));

        return requests.stream()
                .map(entity -> toHistoryResponse(entity, audioByRequestId.get(entity.getId())))
                .toList();
    }

    private SpeechHistoryResponse toHistoryResponse(
            SpeechRequest entity, AudioFileResponse audioFile) {
        return new SpeechHistoryResponse(
                entity.getId(),
                entity.getText(),
                entity.getLanguage(),
                entity.getVoice(),
                entity.getCreatedAt(),
                audioFile
        );
    }
}
