package com.ai.chat.guardrail;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class BasicInputGuardrailImpl implements InputGuardrail {

    private final Logger logger = LoggerFactory.getLogger(BasicInputGuardrailImpl.class);

    @Override
    public GuardrailResult validate(String input) {
        if (input == null || input.trim().isEmpty()) {
            logger.info("Input validation failed: Input cannot be null or empty.");
            return GuardrailResult.block("Input cannot be null or empty.");
        }
        if (input.length() > 50) {
            logger.info("Input validation failed: Input exceeds maximum length of 1000 characters.");
            return GuardrailResult.block("Input exceeds maximum length of 1000 characters.");
        }
        // Add more validation rules as needed
        return GuardrailResult.allow();
    }

}
