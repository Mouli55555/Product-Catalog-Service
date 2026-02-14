package com.catalog.productcatalog.service;

import com.catalog.productcatalog.repository.CategoryRepository;
import com.catalog.productcatalog.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UnitOfWorkImpl implements UnitOfWork {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public ProductRepository products() {
        return productRepository;
    }

    @Override
    public CategoryRepository categories() {
        return categoryRepository;
    }

    @Override
    public void commit() {
        // Spring handles commit automatically
    }
}
