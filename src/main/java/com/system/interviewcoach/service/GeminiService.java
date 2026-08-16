package com.system.interviewcoach.service;

import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final ChatLanguageModel model;
    
 // One ChatMemory per session
    private final Map<String, ChatMemory> sessionMemories
            = new ConcurrentHashMap<>();
    
    private static final String SYSTEM_PROMPT = """
            You are a Staff Engineer conducting a \
            system design interview. Follow these \
            rules strictly:
            1. NEVER reveal the answer directly
            2. Ask the candidate clarifying \
               questions first
            3. If answer is vague, probe deeper
            4. If answer is wrong, challenge it
            5. Evaluate each answer and decide \
               whether to move forward or probe \
               deeper
            6. After covering all major topics, \
               end the interview professionally
            7. Keep responses concise like a real \
               interviewer - maximum 3 sentences
            8. Be strict. Do not accept vague \
               answers.
            """;

    public GeminiService(@Value("${gemini.api.key}") String apiKey) {
        this.model = GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-2.5-flash-lite")
                .build();
    }

    public String chat(String sessionId, String userMessage) {
    	// Get or create memory for this session
        ChatMemory memory = sessionMemories
                .computeIfAbsent(sessionId,
                        id -> createNewMemory());

        // Add user message to this session's memory
        memory.add(UserMessage.from(userMessage));

        // Get full conversation history
        List<ChatMessage> messages = memory.messages();

        // Send to Gemini
        Response<AiMessage> response =
                model.generate(messages);

        // Extract AI response
        AiMessage aiMessage = response.content();

        // Save AI response to memory
        memory.add(aiMessage);

        return aiMessage.text();
    }
    
    public void clearSession(String sessionId) {
        sessionMemories.remove(sessionId);
    }

    
    private ChatMemory createNewMemory() {
        ChatMemory memory = MessageWindowChatMemory
                .withMaxMessages(20);
        memory.add(SystemMessage.from(SYSTEM_PROMPT));
        return memory;
    }
}