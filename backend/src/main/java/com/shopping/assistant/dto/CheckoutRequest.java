package com.shopping.assistant.dto;

public class CheckoutRequest {
    private String sessionId;
    private String shippingAddress;
    private String paymentMethod;

    public CheckoutRequest() {}

    public CheckoutRequest(String sessionId, String shippingAddress, String paymentMethod) {
        this.sessionId = sessionId;
        this.shippingAddress = shippingAddress;
        this.paymentMethod = paymentMethod;
    }

    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }

    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
}
