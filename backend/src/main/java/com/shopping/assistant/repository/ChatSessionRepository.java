package com.shopping.assistant.repository;

import com.shopping.assistant.model.ChatMessage;
import com.shopping.assistant.model.ChatSession;
import com.shopping.assistant.model.Category;
import com.shopping.assistant.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChatSessionRepository extends JpaRepository<ChatSession, Long> {
    Optional<ChatSession> findBySessionId(String sessionId);
}
