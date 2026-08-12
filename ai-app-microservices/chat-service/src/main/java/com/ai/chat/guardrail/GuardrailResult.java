package com.ai.chat.guardrail;

public record GuardrailResult(
        boolean allowed,
        String reason
) {

    public static GuardrailResult allow() {
        return new GuardrailResult(true, null);
    }

    public static GuardrailResult block(String reason) {
        return new GuardrailResult(false, reason);
    }
}
