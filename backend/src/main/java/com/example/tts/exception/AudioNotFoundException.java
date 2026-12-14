package com.example.tts.exception;

public class AudioNotFoundException extends RuntimeException {

    public AudioNotFoundException(String message) {
        super(message);
    }
}
