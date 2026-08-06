package com.ai.rag.model.retrieval;

public record QuerySourceResponse(
        String source,
        String page,
        String content
) {
}