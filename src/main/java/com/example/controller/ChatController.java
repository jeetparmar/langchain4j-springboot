package com.example.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.ChatRequest;
import com.example.dto.ChatResponse;
import com.example.service.ConversationService;

import dev.langchain4j.model.chat.ChatModel;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final ChatModel chatModel;
    private final ConversationService conversationService;

    public ChatController(ChatModel chatModel, ConversationService conversationService) {
        this.chatModel = chatModel;
        this.conversationService = conversationService;
    }

    @PostMapping("/chat")
    public ResponseEntity<?> chat(@RequestBody ChatRequest request) {
        if (request.message() == null || request.message().isBlank()) {
            return ResponseEntity.badRequest().body(new ChatResponse("Message must not be empty.",
                    request.conversationId()));
        }
        if (request.conversationId() != null && request.conversationId().length() > 100) {
            return ResponseEntity.badRequest().body(new ChatResponse("Conversation ID must not exceed 100 characters.",
                    null));
        }
        String conversationId = request.conversationId() == null || request.conversationId().isBlank()
                ? UUID.randomUUID().toString()
                : request.conversationId();
        try {
            String response = conversationService.chat(conversationId, request.message());
            return ResponseEntity.ok(new ChatResponse(response, conversationId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body(new ChatResponse("LLM call failed: " + e.getMessage(), conversationId));
        }
    }

    @DeleteMapping("/chat")
    public ResponseEntity<Void> clearConversation(@RequestParam String conversationId) {
        conversationService.clear(conversationId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/chat")
    public String chatGet(
            @RequestParam(name = "message", defaultValue = "Say hello in one sentence.") String message) {
        return chatModel.chat(message);
    }
}
