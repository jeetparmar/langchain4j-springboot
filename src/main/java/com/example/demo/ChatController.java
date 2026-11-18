package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import dev.langchain4j.model.chat.ChatModel;

@RestController
@RequestMapping("/api")
public class ChatController {

    // Provided automatically by the LangChain4j Spring Boot starter
    private final ChatModel chatModel;

    public ChatController(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @PostMapping("/chat")
    public ResponseEntity<?> chat(@RequestBody ChatRequest request) {
        if (request.message() == null || request.message().isBlank()) {
            return ResponseEntity.badRequest().body(new ChatResponse("Message must not be empty."));
        }
        try {
            String response = chatModel.chat(request.message());
            return ResponseEntity.ok(new ChatResponse(response));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body(new ChatResponse("LLM call failed: " + e.getMessage()));
        }
    }

    @GetMapping("/chat")
    public String chatGet(
            @RequestParam(name = "message", defaultValue = "Say hello in one sentence.") String message) {
        return chatModel.chat(message);
    }
}
