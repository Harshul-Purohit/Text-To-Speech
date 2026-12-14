package com.example.tts.dto;

import java.time.LocalDateTime;

public class TtsResponse {

    private String status;
    private String message;
    private String requestId;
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
            int textLength,
            String language,
            String voice,
            LocalDateTime createdAt) {
        this.status = status;
        this.message = message;
        this.requestId = requestId;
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
