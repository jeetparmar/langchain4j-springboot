package com.example.service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;

@Component
public class ConversationMemoryStore {

    private static final int MAX_MESSAGES = 20;

    private final ConcurrentMap<String, ChatMemory> memories = new ConcurrentHashMap<>();

    @Bean
    ChatMemoryProvider chatMemoryProvider() {
        return memoryId -> memories.computeIfAbsent(
                memoryId.toString(),
                id -> MessageWindowChatMemory.builder()
                        .id(id)
                        .maxMessages(MAX_MESSAGES)
                        .build());
    }

    public void clear(String conversationId) {
        memories.remove(conversationId);
    }
}
