package com.ai.rag.model;

public record IngestionResponse(
    String documentId,
    String status,
    Integer chunkCreated,
    String message
){}
