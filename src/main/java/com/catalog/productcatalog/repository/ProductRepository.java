package com.catalog.productcatalog.repository;

import com.catalog.productcatalog.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface ProductRepository
        extends JpaRepository<Product, UUID> {

    // Advanced Search
    @Query("""
        SELECT DISTINCT p FROM Product p
        LEFT JOIN p.categories c
        WHERE
          (:q IS NULL OR
           LOWER(p.name) LIKE LOWER(CONCAT('%', :q, '%')) OR
           LOWER(p.description) LIKE LOWER(CONCAT('%', :q, '%')))
        AND
          (:categoryId IS NULL OR c.id = :categoryId)
        AND
          (:minPrice IS NULL OR p.price >= :minPrice)
        AND
          (:maxPrice IS NULL OR p.price <= :maxPrice)
    """)
    List<Product> searchProducts(

            @Param("q") String q,

            @Param("categoryId") UUID categoryId,

            @Param("minPrice") Double minPrice,

            @Param("maxPrice") Double maxPrice
    );
}
