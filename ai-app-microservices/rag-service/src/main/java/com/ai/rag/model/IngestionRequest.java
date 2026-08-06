package com.ai.rag.model;

public record IngestionRequest(
        String documentName,
        String content
) {
}
