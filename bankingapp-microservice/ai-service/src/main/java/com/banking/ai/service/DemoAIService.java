package com.banking.ai.service;

import com.banking.ai.tool.DemoAITool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DemoAIService {
    @Autowired
    private DemoAITool demoAITool;
    private final ChatClient chatClient;

    public DemoAIService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String askModel(String prompt) {


        return chatClient.prompt(prompt)
                .tools(demoAITool)
                .call()
                .content();

    }
}
