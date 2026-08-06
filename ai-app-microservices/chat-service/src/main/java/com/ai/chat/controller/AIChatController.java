package com.ai.chat.controller;


import com.ai.chat.model.AIChatModel;
import com.ai.chat.service.AIChatService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/v1/ai")
public class AIChatController {

    private static final Logger log = LoggerFactory.getLogger(AIChatController.class);

    private AIChatService aiChatService;

    public AIChatController(AIChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @PostMapping("/chat")
    public ResponseEntity<AIChatModel> chat(@RequestParam String userInput) {
        log.info("START: inside the AIChatController.chat() method");
        log.info("Received user input: {}", userInput);

        if (userInput == null || userInput.trim().isEmpty()) {
            log.warn("User input is empty");
            throw new IllegalArgumentException("User input cannot be empty");
        }
        return ResponseEntity.ok(aiChatService.getChatResponse(userInput));


    }

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamChat(@RequestParam String userInput) {
        log.info("START: inside the AIChatController.streamChat() method");
        log.info("Received user input for streaming: {}", userInput);
        try {
            if (userInput == null || userInput.trim().isEmpty()) {
                log.warn("User input is empty for streaming");
                return Flux.error(new IllegalArgumentException("User input cannot be empty"));
            }
            return aiChatService.streamChatResponse(userInput);

        } catch (Exception e) {
            log.error("Error while processing user input for streaming: {}", e.getMessage());
            return Flux.error(new RuntimeException("Internal server error"));
        }
    }
}
