package com.shopping.assistant.controller;

import com.shopping.assistant.dto.ChatMessageRequest;
import com.shopping.assistant.dto.ChatMessageResponse;
import com.shopping.assistant.model.ChatMessage;
import com.shopping.assistant.repository.ChatMessageRepository;
import com.shopping.assistant.service.ai.AiOrchestratorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    private final AiOrchestratorService aiOrchestratorService;
    private final ChatMessageRepository chatMessageRepository;

    public ChatController(AiOrchestratorService aiOrchestratorService, ChatMessageRepository chatMessageRepository) {
        this.aiOrchestratorService = aiOrchestratorService;
        this.chatMessageRepository = chatMessageRepository;
    }

    @PostMapping("/message")
    public ResponseEntity<ChatMessageResponse> processMessage(@RequestBody ChatMessageRequest request) {
        String sessionId = request.getSessionId();
        if (sessionId == null || sessionId.trim().isEmpty()) {
            sessionId = "sess-" + UUID.randomUUID().toString().substring(0, 8);
        }

        ChatMessageResponse response = aiOrchestratorService.processUserMessage(sessionId, request.getMessage());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/history/{sessionId}")
    public ResponseEntity<List<ChatMessage>> getChatHistory(@PathVariable String sessionId) {
        List<ChatMessage> history = chatMessageRepository.findBySessionIdOrderByCreatedAtAsc(sessionId);
        return ResponseEntity.ok(history);
    }
}
