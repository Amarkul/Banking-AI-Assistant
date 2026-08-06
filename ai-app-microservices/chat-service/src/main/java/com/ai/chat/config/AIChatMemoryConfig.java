package com.ai.chat.config;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.mongo.MongoChatMemoryRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestClient;

@Configuration
public class AIChatMemoryConfig {


    /* this bean is created for testing purposes,
    to use an in-memory chat memory instead of the default one  */
    @Bean
    public ChatMemory chatMemory() {
        return MessageWindowChatMemory
                .builder()
                .maxMessages(20)
                .build();
    }


    /* this bean is created for testing purposes,
    to use a remote chat memory service instead of the default in-memory one */
    @Bean
    public AIRemoteChatMemory aiRemoteChatMemory(RestClient.Builder restClientBuilder) {
        return new AIRemoteChatMemory(restClientBuilder);
    }


    /* this bean is created for testing purposes,
    to use a MongoDB chat memory instead of the default in-memory one
     */
    @Bean
    @Primary
    public ChatMemory mongoDbChatMemory(MongoChatMemoryRepository mongoChatMemoryRepository) {
        return MessageWindowChatMemory
                .builder()
                .chatMemoryRepository(mongoChatMemoryRepository)
                .maxMessages(20)
                .build();
    }

}
