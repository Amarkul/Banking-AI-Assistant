package com.banking.ai.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class DemoAITool {

    @Tool(description = "Reverses the input string")
    public String reverseText(String input) {
        return new StringBuilder(input).reverse().toString();
    }

    @Tool(description = "Counts the number of words in the input string")
    public int wordCount(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        String[] words = input.trim().split("\\s+");
        return words.length;
    }
}
