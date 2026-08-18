package com.shopping.assistant.dto;

import com.shopping.assistant.model.CartItem;
import java.math.BigDecimal;

public class CartItemDto {
    private Long id;
    private ProductDto product;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal itemTotal;
    private Boolean addedByAi;

    public CartItemDto() {}

    public CartItemDto(Long id, ProductDto product, Integer quantity, BigDecimal unitPrice, BigDecimal itemTotal, Boolean addedByAi) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.itemTotal = itemTotal;
        this.addedByAi = addedByAi;
    }

    public static CartItemDtoBuilder builder() {
        return new CartItemDtoBuilder();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public ProductDto getProduct() { return product; }
    public void setProduct(ProductDto product) { this.product = product; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public BigDecimal getItemTotal() { return itemTotal; }
    public void setItemTotal(BigDecimal itemTotal) { this.itemTotal = itemTotal; }

    public Boolean getAddedByAi() { return addedByAi; }
    public void setAddedByAi(Boolean addedByAi) { this.addedByAi = addedByAi; }

    public static CartItemDto fromEntity(CartItem item) {
        if (item == null) return null;
        BigDecimal total = item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
        return CartItemDto.builder()
                .id(item.getId())
                .product(ProductDto.fromEntity(item.getProduct()))
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .itemTotal(total)
                .addedByAi(item.getAddedByAi())
                .build();
    }

    public static class CartItemDtoBuilder {
        private Long id;
        private ProductDto product;
        private Integer quantity;
        private BigDecimal unitPrice;
        private BigDecimal itemTotal;
        private Boolean addedByAi;

        public CartItemDtoBuilder id(Long id) { this.id = id; return this; }
        public CartItemDtoBuilder product(ProductDto product) { this.product = product; return this; }
        public CartItemDtoBuilder quantity(Integer quantity) { this.quantity = quantity; return this; }
        public CartItemDtoBuilder unitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; return this; }
        public CartItemDtoBuilder itemTotal(BigDecimal itemTotal) { this.itemTotal = itemTotal; return this; }
        public CartItemDtoBuilder addedByAi(Boolean addedByAi) { this.addedByAi = addedByAi; return this; }

        public CartItemDto build() {
            return new CartItemDto(id, product, quantity, unitPrice, itemTotal, addedByAi);
        }
    }
}
