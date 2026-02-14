package com.catalog.productcatalog.controller;

import com.catalog.productcatalog.dto.ProductRequest;
import com.catalog.productcatalog.dto.ProductResponse;
import com.catalog.productcatalog.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // Create Product (201)
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            @Valid @RequestBody ProductRequest request
    ) {
        return ResponseEntity.status(201)
                .body(productService.createProduct(request));
    }

    // Get All
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable UUID id,
            @Valid @RequestBody ProductRequest request
    ) {
        return ResponseEntity.ok(
                productService.updateProduct(id, request)
        );
    }

    // Delete (204)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable UUID id
    ) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    // Search API
    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> searchProducts(

            @RequestParam(required = false) String q,

            @RequestParam(required = false) UUID categoryId,

            @RequestParam(required = false) Double minPrice,

            @RequestParam(required = false) Double maxPrice,

            @RequestParam(defaultValue = "0") int skip,

            @RequestParam(defaultValue = "10") int limit
    ) {

        return ResponseEntity.ok(
                productService.searchProducts(
                        q,
                        categoryId,
                        minPrice,
                        maxPrice,
                        skip,
                        limit
                )
        );
    }
}
