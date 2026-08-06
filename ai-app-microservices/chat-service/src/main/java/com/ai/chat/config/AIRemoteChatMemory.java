package com.ai.chat.config;

import com.ai.chat.model.CommonChatMessageDto;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;

@Component
public class AIRemoteChatMemory implements ChatMemory {

    private final RestClient restClient;

    public AIRemoteChatMemory(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder
                .baseUrl("http://localhost:7075/api/memory") // Replace with your actual base URL
                .build();
    }

    @Override
    public void add(String sessionId, List<Message> messages) {
        messages.forEach(m -> restClient.post()
                .uri("/{sessionId}/messages", sessionId)
                .body(toDto(m))
                .retrieve()
                .toBodilessEntity());
    }

    @Override
    public List<Message> get(String sessionId) {
        CommonChatMessageDto[] dtos = restClient.get()
                .uri("/{sessionId}/messages", sessionId)
                .retrieve()
                .body(CommonChatMessageDto[].class);

        return Arrays.stream(dtos)
                .map(this::toMessage)
                .toList();
    }

    @Override
    public void clear(String sessionId) {
        restClient.delete().uri("/{id}", sessionId).retrieve().toBodilessEntity();
    }

    private CommonChatMessageDto toDto(Message m) {
        String role = m instanceof UserMessage ? "user" : "assistant";
        return new CommonChatMessageDto(role, m.getText(), Instant.now());
    }

    private Message toMessage(CommonChatMessageDto dto) {
        return dto.role().equals("user")
                ? new UserMessage(dto.content())
                : new AssistantMessage(dto.content());
    }
}
