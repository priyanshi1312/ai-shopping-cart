package com.shopping.assistant.controller;

import com.shopping.assistant.dto.ProductDto;
import com.shopping.assistant.service.product.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<ProductDto>> searchProducts(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String tag) {

        if (tag != null && !tag.isEmpty()) {
            return ResponseEntity.ok(productService.getProductsByTag(tag));
        }

        if (query == null && maxPrice == null && categoryId == null) {
            return ResponseEntity.ok(productService.getAllProducts());
        }

        return ResponseEntity.ok(productService.searchCatalog(query, maxPrice, categoryId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
