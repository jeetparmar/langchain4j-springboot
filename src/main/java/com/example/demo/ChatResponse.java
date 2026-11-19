package com.example.demo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "The model's reply")
public record ChatResponse(String reply, String conversationId) {
}
