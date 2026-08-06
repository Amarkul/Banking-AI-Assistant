package com.ai.chat.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.ai.chat.metadata.Usage;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AIChatModel {

    private String id;          // response ID
    private String model;       // model name (e.g., gpt-4)
    private String content;     // actual AI output text
    private String created;

    @JsonIgnore
    private Usage usage;        // optional: token usage info
}
