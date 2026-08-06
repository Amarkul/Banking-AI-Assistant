package com.ai.memory.model;

import java.time.Instant;

public record CommonChatMessageDto(
        String role,
        String content,
        Instant timestamp
) {}
