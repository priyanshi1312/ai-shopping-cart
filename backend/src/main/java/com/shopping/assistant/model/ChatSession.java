package com.shopping.assistant.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "chat_sessions")
public class ChatSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "session_id", nullable = false, unique = true)
    private String sessionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private String title;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public ChatSession() {}

    public ChatSession(Long id, String sessionId, User user, String title, LocalDateTime createdAt) {
        this.id = id;
        this.sessionId = sessionId;
        this.user = user;
        this.title = title;
        this.createdAt = createdAt;
    }

    public static ChatSessionBuilder builder() {
        return new ChatSessionBuilder();
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static class ChatSessionBuilder {
        private Long id;
        private String sessionId;
        private User user;
        private String title;
        private LocalDateTime createdAt;

        public ChatSessionBuilder id(Long id) { this.id = id; return this; }
        public ChatSessionBuilder sessionId(String sessionId) { this.sessionId = sessionId; return this; }
        public ChatSessionBuilder user(User user) { this.user = user; return this; }
        public ChatSessionBuilder title(String title) { this.title = title; return this; }
        public ChatSessionBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public ChatSession build() {
            return new ChatSession(id, sessionId, user, title, createdAt);
        }
    }
}
