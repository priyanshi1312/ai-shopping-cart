package com.shopping.assistant.controller;

import com.shopping.assistant.dto.AddToCartRequest;
import com.shopping.assistant.dto.CartDto;
import com.shopping.assistant.service.cart.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/cart")
@CrossOrigin(origins = "*")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public ResponseEntity<CartDto> getCart(@RequestParam String sessionId) {
        return ResponseEntity.ok(cartService.getCartDto(sessionId));
    }

    @PostMapping("/items")
    public ResponseEntity<CartDto> addItem(@RequestBody AddToCartRequest request) {
        return ResponseEntity.ok(cartService.addItemToCart(
                request.getSessionId(),
                request.getProductId(),
                request.getQuantity() != null ? request.getQuantity() : 1,
                false
        ));
    }

    @PutMapping("/items/{productId}")
    public ResponseEntity<CartDto> updateQuantity(
            @PathVariable Long productId,
            @RequestParam String sessionId,
            @RequestParam int quantity) {
        return ResponseEntity.ok(cartService.updateItemQuantity(sessionId, productId, quantity));
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<CartDto> removeItem(
            @PathVariable Long productId,
            @RequestParam String sessionId) {
        return ResponseEntity.ok(cartService.removeItemFromCart(sessionId, productId));
    }

    @DeleteMapping
    public ResponseEntity<CartDto> clearCart(@RequestParam String sessionId) {
        return ResponseEntity.ok(cartService.clearCart(sessionId));
    }

    @PostMapping("/budget")
    public ResponseEntity<CartDto> setBudget(
            @RequestParam String sessionId,
            @RequestParam BigDecimal maxBudget) {
        return ResponseEntity.ok(cartService.enforceBudgetConstraint(sessionId, maxBudget));
    }
}
