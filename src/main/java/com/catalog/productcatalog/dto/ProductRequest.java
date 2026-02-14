package com.catalog.productcatalog.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
public class ProductRequest {

    private String name;
    private String sku;
    private String description;
    private BigDecimal price;

    private List<UUID> categoryIds;
}
