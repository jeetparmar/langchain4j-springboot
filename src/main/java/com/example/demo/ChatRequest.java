package com.example.demo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "A message to send to the model")
public record ChatRequest(
                @Schema(example = "Explain dependency injection in one sentence.") String message,
                @Schema(description = "Identifies the conversation to continue") String conversationId) {
}
