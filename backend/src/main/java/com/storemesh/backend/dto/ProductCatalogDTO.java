package com.storemesh.backend.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductCatalogDTO {
    private String imageUrl;
    private String title;
    private BigDecimal unitPrice;
}