package org.example.chatbot.controller;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.example.chatbot.dto.ChatRequest;
import org.example.chatbot.dto.ChatResponse;
import org.example.chatbot.service.PhysicsAssistantService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    public final PhysicsAssistantService service;

    public ChatController(PhysicsAssistantService service) {
        this.service = service;
    }

    @PostMapping
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        String answer = service.ask(request);
        return new ChatResponse(answer);
    }
}
