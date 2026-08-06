package com.ai.memory.config;

import com.ai.memory.model.CommonChatMessageDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class AIMemoryStore {

    private final Map<String, List<CommonChatMessageDto>> memoryStore = new ConcurrentHashMap<>();

    public void addMessage(String sessionId, CommonChatMessageDto message) {
        memoryStore.computeIfAbsent(sessionId, k -> new CopyOnWriteArrayList<>())
                .add(message);
    }

    public List<CommonChatMessageDto> getMessages(String sessionId) {
        return memoryStore.getOrDefault(sessionId, List.of());
    }

    public void clearMessages(String sessionId) {
        memoryStore.remove(sessionId);
    }


}
