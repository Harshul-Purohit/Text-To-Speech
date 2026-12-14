package com.example.tts.repository;

import com.example.tts.model.AudioFile;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AudioFileRepository extends MongoRepository<AudioFile, String> {

    Optional<AudioFile> findByRequestId(String requestId);

    List<AudioFile> findByRequestIdIn(Collection<String> requestIds);
}
