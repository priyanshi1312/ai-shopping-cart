package com.shopping.assistant.controller;

import com.shopping.assistant.dto.CheckoutRequest;
import com.shopping.assistant.model.Cart;
import com.shopping.assistant.model.CartItem;
import com.shopping.assistant.model.Order;
import com.shopping.assistant.model.OrderItem;
import com.shopping.assistant.repository.CartRepository;
import com.shopping.assistant.repository.OrderRepository;
import com.shopping.assistant.service.cart.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/checkout")
@CrossOrigin(origins = "*")
public class CheckoutController {

    private final CartService cartService;
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;

    public CheckoutController(CartService cartService, CartRepository cartRepository, OrderRepository orderRepository) {
        this.cartService = cartService;
        this.cartRepository = cartRepository;
        this.orderRepository = orderRepository;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<?> checkout(@RequestBody CheckoutRequest request) {
        Cart cart = cartService.getOrCreateCart(request.getSessionId());

        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Cart is empty. Cannot process checkout.");
            return ResponseEntity.badRequest().body(error);
        }

        BigDecimal total = cart.getItems().stream()
                .map(item -> item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
                .sessionId(request.getSessionId())
                .totalAmount(total)
                .status(Order.OrderStatus.PAID)
                .items(new ArrayList<>())
                .build();

        for (CartItem item : cart.getItems()) {
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(item.getProduct())
                    .quantity(item.getQuantity())
                    .priceAtPurchase(item.getUnitPrice())
                    .build();
            order.getItems().add(orderItem);
        }

        orderRepository.save(order);

        cart.setStatus(Cart.CartStatus.CHECKED_OUT);
        cartRepository.save(cart);

        Map<String, Object> response = new HashMap<>();
        response.put("orderId", order.getId());
        response.put("totalAmount", order.getTotalAmount());
        response.put("status", order.getStatus().name());
        response.put("message", "Order placed successfully!");

        return ResponseEntity.ok(response);
    }
}
