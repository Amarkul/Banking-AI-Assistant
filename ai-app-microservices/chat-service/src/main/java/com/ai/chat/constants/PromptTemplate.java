package com.ai.chat.constants;

public class PromptTemplate {
    public static final String PROMPT_TEMPLATE = "You are a helpful assistant. Answer the following question: %s";
    public static String structuredPrompt = """
                Return the response in JSON format with these fields:
                {
                    "id": "string",
                    "model": "string",
                    "content": "string",
                    "created": "string",
                    "usage": {
                                "promptTokens": 0,
                                "completionTokens": 0,
                                "totalTokens": 0
                              }
                    }

                    Now answer the question: %s
                    """;

    public static String structuredPromptWithMemory = """
            Return the response in JSON format with these fields:
            {
                "id": "string",
                "model": "string",
                "content": "string",
                "created": "string",
                "usage": {
                            "promptTokens": 0,
                            "completionTokens": 0,
                            "totalTokens": 0
                          }
                }
                
            Rules:
            - In "content", write a natural assistant reply to the user query.
            - Use conversation memory (previous user turns) to recall facts  if any.
            - Do not just repeat the user input.
            - Always respond as a helpful assistant.

            Now answer the question: %s
            """;
}
