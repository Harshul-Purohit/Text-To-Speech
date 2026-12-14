package com.example.tts.provider;

public interface TtsProvider {

    TtsProviderResult generateSpeech(String text, String language, String voice);
}
