package com.catalog.productcatalog.service.impl;

import com.catalog.productcatalog.dto.ProductRequest;
import com.catalog.productcatalog.dto.ProductResponse;
import com.catalog.productcatalog.entity.Category;
import com.catalog.productcatalog.entity.Product;
import com.catalog.productcatalog.repository.CategoryRepository;
import com.catalog.productcatalog.repository.ProductRepository;
import com.catalog.productcatalog.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    // Create
    @Override
    public ProductResponse createProduct(ProductRequest request) {

        List<Category> categories =
                categoryRepository.findAllById(
                        request.getCategoryIds()
                );

        Product product = Product.builder()
                .name(request.getName())
                .sku(request.getSku())
                .description(request.getDescription())
                .price(request.getPrice())
                .categories(categories)
                .build();

        return mapToResponse(
                productRepository.save(product)
        );
    }

    // Get All
    @Override
    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get By ID
    @Override
    public ProductResponse getProductById(UUID id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Product not found: " + id
                        ));

        return mapToResponse(product);
    }

    // Update
    @Override
    public ProductResponse updateProduct(
            UUID id,
            ProductRequest request
    ) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Product not found: " + id
                        ));

        product.setName(request.getName());
        product.setSku(request.getSku());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());

        List<Category> categories =
                categoryRepository.findAllById(
                        request.getCategoryIds()
                );

        product.setCategories(categories);

        return mapToResponse(
                productRepository.save(product)
        );
    }

    // Delete
    @Override
    public void deleteProduct(UUID id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Product not found: " + id
                        ));

        productRepository.delete(product);
    }

    // Search
    @Override
    public List<ProductResponse> searchProducts(
            String q,
            UUID categoryId,
            Double minPrice,
            Double maxPrice,
            int skip,
            int limit
    ) {

        List<Product> products =
                productRepository.searchProducts(
                        q,
                        categoryId,
                        minPrice,
                        maxPrice
                );

        return products.stream()
                .skip(skip)
                .limit(limit)
                .map(this::mapToResponse)
                .toList();
    }

    // Mapper
    private ProductResponse mapToResponse(Product product) {

        List<String> categories =
                product.getCategories()
                        .stream()
                        .map(Category::getName)
                        .toList();

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .sku(product.getSku())
                .description(product.getDescription())
                .price(product.getPrice())
                .categories(categories)
                .build();
    }
}
