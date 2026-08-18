package com.shopping.assistant.dto;

public class AddToCartRequest {
    private String sessionId;
    private Long productId;
    private Integer quantity;

    public AddToCartRequest() {}

    public AddToCartRequest(String sessionId, Long productId, Integer quantity) {
        this.sessionId = sessionId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
