package com.example.tts.dto;

import jakarta.validation.constraints.NotBlank;

public class TtsRequest {

    @NotBlank(message = "Text must not be blank")
    private String text;

    @NotBlank(message = "Language must not be blank")
    private String language;

    @NotBlank(message = "Voice must not be blank")
    private String voice;

    public TtsRequest() {
    }

    public TtsRequest(String text, String language, String voice) {
        this.text = text;
        this.language = language;
        this.voice = voice;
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
}
