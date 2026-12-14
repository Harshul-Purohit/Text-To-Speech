package com.example.tts.model;

import java.time.LocalDateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "speech_requests")
public class SpeechRequest {

    @Id
    private String id;

    private String text;
    private String language;
    private String voice;
    private LocalDateTime createdAt;

    public SpeechRequest() {
    }

    public SpeechRequest(String text, String language, String voice, LocalDateTime createdAt) {
        this.text = text;
        this.language = language;
        this.voice = voice;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
}
