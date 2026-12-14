package com.example.tts.config;

import com.example.tts.provider.MockTtsProvider;
import com.example.tts.provider.TtsProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TtsProviderConfig {

    @Bean
    @ConditionalOnProperty(name = "tts.provider.type", havingValue = "mock", matchIfMissing = true)
    public TtsProvider mockTtsProvider(
            @Value("${tts.provider.enabled:false}") boolean providerEnabled) {
        return new MockTtsProvider(providerEnabled);
    }
}
