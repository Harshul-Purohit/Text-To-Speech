package com.example.tts.provider;

public class MockTtsProvider implements TtsProvider {

    private final boolean providerEnabled;

    public MockTtsProvider(boolean providerEnabled) {
        this.providerEnabled = providerEnabled;
    }

    @Override
    public TtsProviderResult generateSpeech(String text, String language, String voice) {
        String reason = providerEnabled
                ? "real TTS provider integration is not implemented yet (mock provider fallback active)"
                : "audio generation is disabled and not implemented yet (mock provider active)";
        return TtsProviderResult.notImplemented("MOCK", reason);
    }
}
