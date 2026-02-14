package com.catalog.productcatalog.service;

import com.catalog.productcatalog.dto.ProductRequest;
import com.catalog.productcatalog.dto.ProductResponse;

import java.util.List;
import java.util.UUID;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);

    List<ProductResponse> getAllProducts();

    ProductResponse getProductById(UUID id);

    ProductResponse updateProduct(UUID id, ProductRequest request);

    void deleteProduct(UUID id);

    // Search
    List<ProductResponse> searchProducts(
            String q,
            UUID categoryId,
            Double minPrice,
            Double maxPrice,
            int skip,
            int limit
    );
}
