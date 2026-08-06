package com.ai.chat.service;

import com.ai.chat.constants.PromptTemplate;
import com.ai.chat.model.AIChatModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class AIChatService {

    private static final Logger log = LoggerFactory.getLogger(AIChatService.class);
    private final ChatClient chatClient;

    public AIChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public AIChatModel getChatResponse(String userInput) {
        log.info("START: inside the AIChatService.getChatResponse() method");

        String finalPrompt = String.format(PromptTemplate.structuredPrompt, userInput);
        try {
             AIChatModel chatModelResponse = chatClient.prompt()
                    .user(finalPrompt)
                    .call()
                    .entity(AIChatModel.class);

             log.info("Chat response received: {}", chatModelResponse.getContent());
             return chatModelResponse;
        } catch (Exception e) {
            log.error("Error while getting chat response: {}", e.getMessage());
            throw new RuntimeException("Failed to get chat response", e);
        }
    }

    public Flux<String> streamChatResponse(String userInput) {
        log.info("START: inside the AIChatService.streamChatResponse() method");

        try {
            return chatClient.prompt()
                    .user(userInput)
                    .stream()
                    .content();
        } catch (Exception e) {
            log.error("Error while streaming chat response: {}", e.getMessage());
            return Flux.error(new RuntimeException("Failed to stream chat response", e));
        }
    }
}
