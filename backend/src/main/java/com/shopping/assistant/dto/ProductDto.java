package com.shopping.assistant.dto;

import com.shopping.assistant.model.Product;

import java.math.BigDecimal;

public class ProductDto {
    private Long id;
    private String sku;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
    private String categoryName;
    private String imageUrl;
    private String tags;
    private Double rating;

    public ProductDto() {}

    public ProductDto(Long id, String sku, String name, String description, BigDecimal price,
                      Integer stockQuantity, String categoryName, String imageUrl, String tags, Double rating) {
        this.id = id;
        this.sku = sku;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.categoryName = categoryName;
        this.imageUrl = imageUrl;
        this.tags = tags;
        this.rating = rating;
    }

    public static ProductDtoBuilder builder() {
        return new ProductDtoBuilder();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public static ProductDto fromEntity(Product p) {
        if (p == null) return null;
        return ProductDto.builder()
                .id(p.getId())
                .sku(p.getSku())
                .name(p.getName())
                .description(p.getDescription())
                .price(p.getPrice())
                .stockQuantity(p.getStockQuantity())
                .categoryName(p.getCategory() != null ? p.getCategory().getName() : null)
                .imageUrl(p.getImageUrl())
                .tags(p.getTags())
                .rating(p.getRating())
                .build();
    }

    public static class ProductDtoBuilder {
        private Long id;
        private String sku;
        private String name;
        private String description;
        private BigDecimal price;
        private Integer stockQuantity;
        private String categoryName;
        private String imageUrl;
        private String tags;
        private Double rating;

        public ProductDtoBuilder id(Long id) { this.id = id; return this; }
        public ProductDtoBuilder sku(String sku) { this.sku = sku; return this; }
        public ProductDtoBuilder name(String name) { this.name = name; return this; }
        public ProductDtoBuilder description(String description) { this.description = description; return this; }
        public ProductDtoBuilder price(BigDecimal price) { this.price = price; return this; }
        public ProductDtoBuilder stockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; return this; }
        public ProductDtoBuilder categoryName(String categoryName) { this.categoryName = categoryName; return this; }
        public ProductDtoBuilder imageUrl(String imageUrl) { this.imageUrl = imageUrl; return this; }
        public ProductDtoBuilder tags(String tags) { this.tags = tags; return this; }
        public ProductDtoBuilder rating(Double rating) { this.rating = rating; return this; }

        public ProductDto build() {
            return new ProductDto(id, sku, name, description, price, stockQuantity, categoryName, imageUrl, tags, rating);
        }
    }
}
