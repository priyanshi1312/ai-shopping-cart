package com.shopping.assistant.service.product;

import com.shopping.assistant.dto.ProductDto;
import com.shopping.assistant.model.Product;
import com.shopping.assistant.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductDto> searchCatalog(String query, BigDecimal maxPrice, Long categoryId) {
        List<Product> products = productRepository.searchCatalog(query, maxPrice, categoryId);
        return products.stream().map(ProductDto::fromEntity).collect(Collectors.toList());
    }

    public List<ProductDto> getProductsByTag(String tag) {
        List<Product> products = productRepository.findByTag(tag);
        return products.stream().map(ProductDto::fromEntity).collect(Collectors.toList());
    }

    public List<ProductDto> getAllProducts() {
        return productRepository.findAll().stream()
                .map(ProductDto::fromEntity)
                .collect(Collectors.toList());
    }

    public Optional<ProductDto> getProductById(Long id) {
        return productRepository.findById(id).map(ProductDto::fromEntity);
    }

    public Product getProductEntityById(Long id) {
        return productRepository.findById(id).orElse(null);
    }
}
