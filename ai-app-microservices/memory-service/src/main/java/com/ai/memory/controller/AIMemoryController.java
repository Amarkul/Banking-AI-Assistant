package com.ai.memory.controller;

import com.ai.memory.config.AIMemoryStore;
import com.ai.memory.model.CommonChatMessageDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/memory")
public class AIMemoryController {

    private final AIMemoryStore memoryStore;

    public AIMemoryController(AIMemoryStore memoryStore) {
        this.memoryStore = memoryStore;
    }

    @PostMapping("/{sessionId}/messages")
    public void addMessage(@PathVariable String sessionId, @RequestBody CommonChatMessageDto message) {
        memoryStore.addMessage(sessionId, message);
    }

    @GetMapping("/{sessionId}/messages")
    public List<CommonChatMessageDto> getMessages(@PathVariable String sessionId) {
        return memoryStore.getMessages(sessionId);
    }

    @DeleteMapping("/{sessionId}")
    public void clearMessages(@PathVariable String sessionId) {
        memoryStore.clearMessages(sessionId);
    }
}
