package com.example.tts.repository;

import com.example.tts.model.SpeechRequest;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SpeechRequestRepository extends MongoRepository<SpeechRequest, String> {

    List<SpeechRequest> findAllByOrderByCreatedAtDesc();
}
