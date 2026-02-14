package com.catalog.productcatalog.service;

import com.catalog.productcatalog.repository.CategoryRepository;
import com.catalog.productcatalog.repository.ProductRepository;

public interface UnitOfWork {

    ProductRepository products();

    CategoryRepository categories();

    void commit();
}
