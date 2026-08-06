package com.ai.chat.controller;


import com.ai.chat.model.AIChatModel;
import com.ai.chat.service.AIChatMemoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/memory")
public class AIChatMemoryController {

    private final AIChatMemoryService aiChatMemoryService;

    public AIChatMemoryController(AIChatMemoryService aiChatMemoryService) {
        this.aiChatMemoryService = aiChatMemoryService;
    }

    @PostMapping("/{sessionId}")
    public ResponseEntity<String> chat(@PathVariable String sessionId, @RequestBody String userMessage) {
        return ResponseEntity.ok(aiChatMemoryService.chat(sessionId, userMessage));
    }
}
