package com.hr.assistance.model;

import jakarta.validation.constraints.NotBlank;

public record ChatRequest(

        @NotBlank(message = "Question must not be blank")
        String question
) {
}