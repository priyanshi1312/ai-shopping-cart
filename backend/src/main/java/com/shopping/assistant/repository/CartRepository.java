package com.shopping.assistant.repository;

import com.shopping.assistant.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findBySessionIdAndStatus(String sessionId, Cart.CartStatus status);
    Optional<Cart> findBySessionId(String sessionId);
}
