package com.example.ai;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService(chatMemoryProvider = "chatMemoryProvider")
public interface Assistant {

        @SystemMessage("""
                        You are a helpful, concise assistant.
                        Answer the user's latest question using the conversation context.
                        """)
        String chat(@MemoryId String conversationId, @UserMessage String message);
}
