package com.ai.chat.guardrail;

public interface OutputGuardrail {

    GuardrailResult validate(String output);
}
