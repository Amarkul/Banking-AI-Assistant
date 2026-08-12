package com.ai.tool.service;

import com.ai.tool.tools.BankingAccountTool;
import com.ai.tool.tools.CurrentDateTimeTool;
import com.ai.tool.tools.CurrentPriceTool;
import com.ai.tool.tools.WeatherTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.ai.tool.constant.Prompts.SYSTEM_PROMPT;

@Service
public class ToolCallService {

    private final ChatClient chatClient;
    private final CurrentDateTimeTool currentDateTimeTool;
    private final CurrentPriceTool currentPriceTool;
    private final WeatherTool weatherTool;

    private final BankingAccountTool bankingAccountTool;

    public ToolCallService(ChatClient.Builder chatClientBuilder,
                           CurrentDateTimeTool currentDateTimeTool,
                           CurrentPriceTool currentPriceTool,
                           WeatherTool weatherTool,
                           BankingAccountTool bankingAccountTool) {
        this.chatClient = chatClientBuilder
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();
        this.currentDateTimeTool = currentDateTimeTool;
        this.currentPriceTool = currentPriceTool;
        this.weatherTool = weatherTool;
        this.bankingAccountTool = bankingAccountTool;
    }

    public String callLlmWithTool(String userInput) {

        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(userInput)
                .tools(currentDateTimeTool, currentPriceTool, weatherTool, bankingAccountTool)
                .call()
                .content();
    }
}
