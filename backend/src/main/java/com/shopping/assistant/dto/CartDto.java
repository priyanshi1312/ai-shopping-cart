package com.shopping.assistant.dto;

import com.shopping.assistant.model.Cart;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CartDto {
    private Long id;
    private String sessionId;
    private String status;
    private BigDecimal budgetTarget;
    private BigDecimal totalPrice;
    private Integer totalItems;
    private List<CartItemDto> items = new ArrayList<>();

    public CartDto() {}

    public CartDto(Long id, String sessionId, String status, BigDecimal budgetTarget,
                   BigDecimal totalPrice, Integer totalItems, List<CartItemDto> items) {
        this.id = id;
        this.sessionId = sessionId;
        this.status = status;
        this.budgetTarget = budgetTarget;
        this.totalPrice = totalPrice;
        this.totalItems = totalItems;
        this.items = items != null ? items : new ArrayList<>();
    }

    public static CartDtoBuilder builder() {
        return new CartDtoBuilder();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getBudgetTarget() { return budgetTarget; }
    public void setBudgetTarget(BigDecimal budgetTarget) { this.budgetTarget = budgetTarget; }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    public Integer getTotalItems() { return totalItems; }
    public void setTotalItems(Integer totalItems) { this.totalItems = totalItems; }

    public List<CartItemDto> getItems() { return items; }
    public void setItems(List<CartItemDto> items) { this.items = items; }

    public static CartDto fromEntity(Cart cart) {
        if (cart == null) return null;
        List<CartItemDto> itemDtos = cart.getItems() != null ?
                cart.getItems().stream().map(CartItemDto::fromEntity).collect(Collectors.toList()) :
                new ArrayList<>();

        BigDecimal total = itemDtos.stream()
                .map(CartItemDto::getItemTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int count = itemDtos.stream()
                .mapToInt(CartItemDto::getQuantity)
                .sum();

        return CartDto.builder()
                .id(cart.getId())
                .sessionId(cart.getSessionId())
                .status(cart.getStatus().name())
                .budgetTarget(cart.getBudgetTarget())
                .totalPrice(total)
                .totalItems(count)
                .items(itemDtos)
                .build();
    }

    public static class CartDtoBuilder {
        private Long id;
        private String sessionId;
        private String status;
        private BigDecimal budgetTarget;
        private BigDecimal totalPrice;
        private Integer totalItems;
        private List<CartItemDto> items = new ArrayList<>();

        public CartDtoBuilder id(Long id) { this.id = id; return this; }
        public CartDtoBuilder sessionId(String sessionId) { this.sessionId = sessionId; return this; }
        public CartDtoBuilder status(String status) { this.status = status; return this; }
        public CartDtoBuilder budgetTarget(BigDecimal budgetTarget) { this.budgetTarget = budgetTarget; return this; }
        public CartDtoBuilder totalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; return this; }
        public CartDtoBuilder totalItems(Integer totalItems) { this.totalItems = totalItems; return this; }
        public CartDtoBuilder items(List<CartItemDto> items) { this.items = items; return this; }

        public CartDto build() {
            return new CartDto(id, sessionId, status, budgetTarget, totalPrice, totalItems, items);
        }
    }
}
