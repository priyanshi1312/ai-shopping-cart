package com.shopping.assistant.dto;

import java.util.List;

public class ChatMessageResponse {
    private String sessionId;
    private String assistantMessage;
    private String intent;
    private List<ProductDto> recommendedProducts;
    private CartDto cartSummary;

    public ChatMessageResponse() {}

    public ChatMessageResponse(String sessionId, String assistantMessage, String intent,
                               List<ProductDto> recommendedProducts, CartDto cartSummary) {
        this.sessionId = sessionId;
        this.assistantMessage = assistantMessage;
        this.intent = intent;
        this.recommendedProducts = recommendedProducts;
        this.cartSummary = cartSummary;
    }

    public static ChatMessageResponseBuilder builder() {
        return new ChatMessageResponseBuilder();
    }

    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }

    public String getAssistantMessage() { return assistantMessage; }
    public void setAssistantMessage(String assistantMessage) { this.assistantMessage = assistantMessage; }

    public String getIntent() { return intent; }
    public void setIntent(String intent) { this.intent = intent; }

    public List<ProductDto> getRecommendedProducts() { return recommendedProducts; }
    public void setRecommendedProducts(List<ProductDto> recommendedProducts) { this.recommendedProducts = recommendedProducts; }

    public CartDto getCartSummary() { return cartSummary; }
    public void setCartSummary(CartDto cartSummary) { this.cartSummary = cartSummary; }

    public static class ChatMessageResponseBuilder {
        private String sessionId;
        private String assistantMessage;
        private String intent;
        private List<ProductDto> recommendedProducts;
        private CartDto cartSummary;

        public ChatMessageResponseBuilder sessionId(String sessionId) { this.sessionId = sessionId; return this; }
        public ChatMessageResponseBuilder assistantMessage(String assistantMessage) { this.assistantMessage = assistantMessage; return this; }
        public ChatMessageResponseBuilder intent(String intent) { this.intent = intent; return this; }
        public ChatMessageResponseBuilder recommendedProducts(List<ProductDto> recommendedProducts) { this.recommendedProducts = recommendedProducts; return this; }
        public ChatMessageResponseBuilder cartSummary(CartDto cartSummary) { this.cartSummary = cartSummary; return this; }

        public ChatMessageResponse build() {
            return new ChatMessageResponse(sessionId, assistantMessage, intent, recommendedProducts, cartSummary);
        }
    }
}
