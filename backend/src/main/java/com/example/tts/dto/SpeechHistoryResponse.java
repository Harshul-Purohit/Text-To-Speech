package com.example.tts.dto;

import java.time.LocalDateTime;

public class SpeechHistoryResponse {

    private String requestId;
    private String text;
    private String language;
    private String voice;
    private LocalDateTime createdAt;
    private AudioFileResponse audioFile;

    public SpeechHistoryResponse() {
    }

    public SpeechHistoryResponse(
            String requestId,
            String text,
            String language,
            String voice,
            LocalDateTime createdAt) {
        this(requestId, text, language, voice, createdAt, null);
    }

    public SpeechHistoryResponse(
            String requestId,
            String text,
            String language,
            String voice,
            LocalDateTime createdAt,
            AudioFileResponse audioFile) {
        this.requestId = requestId;
        this.text = text;
        this.language = language;
        this.voice = voice;
        this.createdAt = createdAt;
        this.audioFile = audioFile;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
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

    public AudioFileResponse getAudioFile() {
        return audioFile;
    }

    public void setAudioFile(AudioFileResponse audioFile) {
        this.audioFile = audioFile;
    }
}
