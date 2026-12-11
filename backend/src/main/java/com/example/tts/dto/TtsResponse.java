package com.example.tts.dto;

public class TtsResponse {

    private String status;
    private String message;
    private int textLength;
    private String language;
    private String voice;

    public TtsResponse() {
    }

    public TtsResponse(String status, String message, int textLength, String language, String voice) {
        this.status = status;
        this.message = message;
        this.textLength = textLength;
        this.language = language;
        this.voice = voice;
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
}
