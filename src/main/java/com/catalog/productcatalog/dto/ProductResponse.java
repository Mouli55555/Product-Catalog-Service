package com.catalog.productcatalog.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {

    private UUID id;
    private String name;
    private String sku;
    private String description;
    private BigDecimal price;

    // Category Names shown in response
    private List<String> categories;
}
