package com.shopping.assistant.service.cart;

import com.shopping.assistant.dto.CartDto;
import com.shopping.assistant.model.Cart;
import com.shopping.assistant.model.CartItem;
import com.shopping.assistant.model.Product;
import com.shopping.assistant.repository.CartItemRepository;
import com.shopping.assistant.repository.CartRepository;
import com.shopping.assistant.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    private static final Logger log = LoggerFactory.getLogger(CartService.class);

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Cart getOrCreateCart(String sessionId) {
        return cartRepository.findBySessionIdAndStatus(sessionId, Cart.CartStatus.ACTIVE)
                .orElseGet(() -> {
                    Cart newCart = Cart.builder()
                            .sessionId(sessionId)
                            .status(Cart.CartStatus.ACTIVE)
                            .build();
                    return cartRepository.save(newCart);
                });
    }

    @Transactional(readOnly = true)
    public CartDto getCartDto(String sessionId) {
        Cart cart = getOrCreateCart(sessionId);
        return CartDto.fromEntity(cart);
    }

    @Transactional
    public CartDto addItemToCart(String sessionId, Long productId, int quantity, boolean addedByAi) {
        Cart cart = getOrCreateCart(sessionId);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with ID: " + productId));

        Optional<CartItem> existingItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), productId);

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            cartItemRepository.save(item);
        } else {
            CartItem newItem = CartItem.builder()
                    .cart(cart)
                    .product(product)
                    .quantity(quantity)
                    .unitPrice(product.getPrice())
                    .addedByAi(addedByAi)
                    .build();
            cart.getItems().add(newItem);
        }

        cartRepository.save(cart);
        return CartDto.fromEntity(cart);
    }

    @Transactional
    public CartDto removeItemFromCart(String sessionId, Long productId) {
        Cart cart = getOrCreateCart(sessionId);
        cartItemRepository.deleteByCartIdAndProductId(cart.getId(), productId);
        cart.getItems().removeIf(item -> item.getProduct().getId().equals(productId));
        cartRepository.save(cart);
        return CartDto.fromEntity(cart);
    }

    @Transactional
    public CartDto updateItemQuantity(String sessionId, Long productId, int newQuantity) {
        Cart cart = getOrCreateCart(sessionId);
        if (newQuantity <= 0) {
            return removeItemFromCart(sessionId, productId);
        }

        Optional<CartItem> itemOpt = cartItemRepository.findByCartIdAndProductId(cart.getId(), productId);
        if (itemOpt.isPresent()) {
            CartItem item = itemOpt.get();
            item.setQuantity(newQuantity);
            cartItemRepository.save(item);
        }
        cartRepository.save(cart);
        return CartDto.fromEntity(cart);
    }

    @Transactional
    public CartDto clearCart(String sessionId) {
        Cart cart = getOrCreateCart(sessionId);
        cart.getItems().clear();
        cartRepository.save(cart);
        return CartDto.fromEntity(cart);
    }

    @Transactional
    public CartDto setBudgetTarget(String sessionId, BigDecimal budget) {
        Cart cart = getOrCreateCart(sessionId);
        cart.setBudgetTarget(budget);
        cartRepository.save(cart);
        return CartDto.fromEntity(cart);
    }

    @Transactional
    public CartDto enforceBudgetConstraint(String sessionId, BigDecimal maxBudget) {
        Cart cart = getOrCreateCart(sessionId);
        cart.setBudgetTarget(maxBudget);

        BigDecimal currentTotal = cart.getItems().stream()
                .map(item -> item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (currentTotal.compareTo(maxBudget) > 0) {
            List<CartItem> sortedItems = cart.getItems().stream()
                    .sorted(Comparator.comparing(CartItem::getUnitPrice).reversed())
                    .toList();

            for (CartItem item : sortedItems) {
                if (currentTotal.compareTo(maxBudget) <= 0) break;

                BigDecimal itemPrice = item.getUnitPrice();
                int qty = item.getQuantity();

                for (int i = 0; i < qty; i++) {
                    currentTotal = currentTotal.subtract(itemPrice);
                    item.setQuantity(item.getQuantity() - 1);
                    if (currentTotal.compareTo(maxBudget) <= 0) break;
                }
            }

            cart.getItems().removeIf(i -> i.getQuantity() <= 0);
            cartRepository.save(cart);
        }

        return CartDto.fromEntity(cart);
    }
}
