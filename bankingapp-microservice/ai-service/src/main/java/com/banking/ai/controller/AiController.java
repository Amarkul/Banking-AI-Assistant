package com.banking.ai.controller;

import com.banking.ai.model.Transactions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/ai")
public class AiController {

    private static final Logger log = LoggerFactory.getLogger(AiController.class);
    private final ChatClient chatClient;

    public AiController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/generate-response")
    public String generateResponse(@RequestParam(defaultValue = "Spring AI") String topic) {
        return chatClient.prompt()
                .user("Generate a response about " + topic)
                .call()
                .content();
    }

    // 1. Analyze Transaction (POST with JSON body)
    @PostMapping("/analyze-transaction")
    public String analyzeTransaction(@RequestBody Transactions transactions) {

        log.info("Received transaction data for analysis: {}", transactions);

        return chatClient.prompt()
                .user("Analyze this transaction JSON and flag anomalies:  " + transactions)
                .call()
                .content();
    }

    // 2. Generate Notification (POST with JSON body)
    @PostMapping("/generate-notification")
    public String generateNotification(@RequestBody String notificationRequest) {

        log.info("Received notificationRequest data for notification generation: {}", notificationRequest);

        return chatClient.prompt()
                .user("Generate a customer notification for: " + notificationRequest)
                .call()
                .content();
    }

    // 3. Answer Account Query (GET with query param)
    @GetMapping("/answer-account-query")
    public String answerAccountQuery(@RequestParam String query) {
        log.info("Received account query for answering: {}", query);

        return chatClient.prompt()
                .user("Answer this account-related query: " + query)
                .call()
                .content();
    }
}
