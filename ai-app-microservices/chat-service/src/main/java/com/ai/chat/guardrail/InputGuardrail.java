package com.ai.chat.guardrail;

public interface InputGuardrail {

    GuardrailResult validate(String input);
}
