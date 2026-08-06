package com.ai.rag.model;

import java.time.Instant;

public record DocumentMetaData(
    String documentId,
    String documentName,
    String source,
    Instant uploadedAt,
    Integer totalChunks,
    String status
) {
}
