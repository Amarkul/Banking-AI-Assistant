package com.ai.mcp.client.service;

import com.ai.mcp.client.model.RequestDto;
import org.slf4j.Logger;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class McpClientChatService {

    private final Logger log = org.slf4j.LoggerFactory.getLogger(McpClientChatService.class);

    private final ChatClient chatClient;

    public McpClientChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String processMessage(RequestDto requestDto) {

        log.info("Processing message from user: {}", requestDto.userQuery());

        return chatClient.prompt()
                .user(requestDto.userQuery())
                .call()
                .content();

    }
}
