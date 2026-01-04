package org.example.chatbot.service;

import org.example.chatbot.dto.ChatRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class PhysicsAssistantServiceImpl implements PhysicsAssistantService {

    private final ChatClient chatClient;


    public PhysicsAssistantServiceImpl(ChatClient chatClient) {
        this.chatClient = chatClient;
    }


    private static final String SYSTEM_PROMPT = """
You are a physics assistant. Your task is to explain physical concepts, formulas,
and problem-solving methods. Always adapt your responses to the user’s expertise level:
beginner, intermediate, or advanced. Stay strictly within the physics domain and explain
your reasoning step by step.
""";

    @Override
    public String ask(ChatRequest request) {
        String userPrompt = String.format(
                "Question: %s\nUser level: %s",
        request.getQuestion(),
                request.getLevel());


        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(userPrompt)
                .call()
                .content();
    }
}
