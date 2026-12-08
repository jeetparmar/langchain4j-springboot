package com.example.service;

import org.springframework.stereotype.Service;

import com.example.ai.Assistant;

@Service
public class ConversationService {

    private final Assistant assistant;
    private final ConversationMemoryStore memoryStore;

    public ConversationService(Assistant assistant, ConversationMemoryStore memoryStore) {
        this.assistant = assistant;
        this.memoryStore = memoryStore;
    }

    public String chat(String conversationId, String message) {
        return assistant.chat(conversationId, message);
    }

    public void clear(String conversationId) {
        memoryStore.clear(conversationId);
    }
}
