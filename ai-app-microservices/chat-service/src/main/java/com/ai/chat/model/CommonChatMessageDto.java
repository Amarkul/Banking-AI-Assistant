package com.ai.chat.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;


public record CommonChatMessageDto (
        String role,
        String content,
        Instant timestamp
){}
