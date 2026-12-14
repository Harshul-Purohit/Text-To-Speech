package com.example.tts.dto;

import java.time.LocalDateTime;

public class TtsResponse {

    private String status;
    private String message;
    private String requestId;
    private String requestStatus;
    private String audioStatus;
    private boolean audioGenerated;
    private String provider;
    private int textLength;
    private String language;
    private String voice;
    private LocalDateTime createdAt;

    public TtsResponse() {
    }

    public TtsResponse(
            String status,
            String message,
            String requestId,
            String requestStatus,
            String audioStatus,
            boolean audioGenerated,
            String provider,
            int textLength,
            String language,
            String voice,
            LocalDateTime createdAt) {
        this.status = status;
        this.message = message;
        this.requestId = requestId;
        this.requestStatus = requestStatus;
        this.audioStatus = audioStatus;
        this.audioGenerated = audioGenerated;
        this.provider = provider;
        this.textLength = textLength;
        this.language = language;
        this.voice = voice;
        this.createdAt = createdAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
    }

    public String getAudioStatus() {
        return audioStatus;
    }

    public void setAudioStatus(String audioStatus) {
        this.audioStatus = audioStatus;
    }

    public boolean isAudioGenerated() {
        return audioGenerated;
    }

    public void setAudioGenerated(boolean audioGenerated) {
        this.audioGenerated = audioGenerated;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public int getTextLength() {
        return textLength;
    }

    public void setTextLength(int textLength) {
        this.textLength = textLength;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getVoice() {
        return voice;
    }

    public void setVoice(String voice) {
        this.voice = voice;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
