package com.example.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.springframework.stereotype.Service;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;

@Service
public class ConversationService {

    private static final int MAX_MESSAGES = 20;

    private final ChatModel chatModel;
    private final ConcurrentMap<String, ChatMemory> memories = new ConcurrentHashMap<>();

    public ConversationService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String chat(String conversationId, String message) {
        ChatMemory memory = memories.computeIfAbsent(conversationId,
                id -> MessageWindowChatMemory.builder().id(id).maxMessages(MAX_MESSAGES).build());

        synchronized (memory) {
            UserMessage userMessage = UserMessage.from(message);
            List<ChatMessage> messages = new ArrayList<>(memory.messages());
            messages.add(userMessage);

            var response = chatModel.chat(messages).aiMessage();
            memory.add(userMessage);
            memory.add(response);
            return response.text();
        }
    }

    public void clear(String conversationId) {
        memories.remove(conversationId);
    }
}
