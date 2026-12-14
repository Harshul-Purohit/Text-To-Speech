package com.example.tts.provider;

public class TtsProviderResult {

    private final String providerName;
    private final String audioStatus;
    private final boolean audioGenerated;
    private final String message;
    private final byte[] audioData;
    private final String contentType;

    public TtsProviderResult(
            String providerName,
            String audioStatus,
            boolean audioGenerated,
            String message,
            byte[] audioData,
            String contentType) {
        this.providerName = providerName;
        this.audioStatus = audioStatus;
        this.audioGenerated = audioGenerated;
        this.message = message;
        this.audioData = audioData;
        this.contentType = contentType;
    }

    public static TtsProviderResult notImplemented(String providerName, String message) {
        return new TtsProviderResult(providerName, "NOT_IMPLEMENTED", false, message, null, null);
    }

    public static TtsProviderResult generated(
            String providerName, byte[] audioData, String contentType, String message) {
        return new TtsProviderResult(
                providerName, "GENERATED", true, message, audioData, contentType);
    }

    public String getProviderName() {
        return providerName;
    }

    public String getAudioStatus() {
        return audioStatus;
    }

    public boolean isAudioGenerated() {
        return audioGenerated;
    }

    public String getMessage() {
        return message;
    }

    public byte[] getAudioData() {
        return audioData;
    }

    public String getContentType() {
        return contentType;
    }
}
