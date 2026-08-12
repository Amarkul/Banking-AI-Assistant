package com.ai.chat.guardrail;

import org.springframework.stereotype.Component;

@Component
public class BasicOutputGuardrailImpl implements OutputGuardrail {

    @Override
    public GuardrailResult validate(String output) {
        if (output == null || output.trim().isEmpty()) {
            return GuardrailResult.block("Output cannot be null or empty.");
        }
        if (output.length() > 50) {
            return GuardrailResult.block("Output exceeds maximum length of 2000 characters.");
        }
        // Add more validation rules as needed
        return GuardrailResult.allow();
    }
}
