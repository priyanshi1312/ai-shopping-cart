package com.shopping.assistant.repository;

import com.shopping.assistant.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p WHERE " +
           "(:query IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(p.description) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(p.tags) LIKE LOWER(CONCAT('%', :query, '%'))) AND " +
           "(:maxPrice IS NULL OR p.price <= :maxPrice) AND " +
           "(:categoryId IS NULL OR p.category.id = :categoryId) AND " +
           "(p.stockQuantity > 0)")
    List<Product> searchCatalog(@Param("query") String query,
                               @Param("maxPrice") BigDecimal maxPrice,
                               @Param("categoryId") Long categoryId);

    @Query("SELECT p FROM Product p WHERE LOWER(p.tags) LIKE LOWER(CONCAT('%', :tag, '%')) AND p.stockQuantity > 0")
    List<Product> findByTag(@Param("tag") String tag);

    List<Product> findByPriceLessThanEqual(BigDecimal maxPrice);
}
