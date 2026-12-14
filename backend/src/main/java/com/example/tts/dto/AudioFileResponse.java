package com.example.tts.dto;

import java.time.LocalDateTime;

public class AudioFileResponse {

    private String id;
    private String requestId;
    private String fileName;
    private String contentType;
    private long fileSize;
    private LocalDateTime createdAt;

    public AudioFileResponse() {
    }

    public AudioFileResponse(
            String id,
            String requestId,
            String fileName,
            String contentType,
            long fileSize,
            LocalDateTime createdAt) {
        this.id = id;
        this.requestId = requestId;
        this.fileName = fileName;
        this.contentType = contentType;
        this.fileSize = fileSize;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
