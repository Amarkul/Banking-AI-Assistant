package com.banking.ai.controller;

import com.banking.ai.service.DemoAIService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo-ai")
public class DemoAIController {

    private final DemoAIService demoAIService;

    public DemoAIController(DemoAIService demoAIService) {
        this.demoAIService = demoAIService;
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String prompt) {
        return demoAIService.askModel(prompt);
    }

}
