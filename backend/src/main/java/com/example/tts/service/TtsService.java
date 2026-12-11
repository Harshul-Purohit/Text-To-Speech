package com.example.tts.service;

import com.example.tts.dto.TtsRequest;
import com.example.tts.dto.TtsResponse;
import org.springframework.stereotype.Service;

@Service
public class TtsService {

    public TtsResponse processTtsRequest(TtsRequest request) {
        int textLength = request.getText() != null ? request.getText().length() : 0;

        return new TtsResponse(
                "SUCCESS",
                "Text request received successfully",
                textLength,
                request.getLanguage(),
                request.getVoice()
        );
    }
}
