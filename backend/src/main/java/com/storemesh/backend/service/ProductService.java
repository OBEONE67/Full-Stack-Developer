package com.storemesh.backend.service;

import com.storemesh.backend.dto.ProductCatalogDTO;
import com.storemesh.backend.entity.Product;
import com.storemesh.backend.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductCatalogDTO> getProductCatalog() {
        List<Product> products = productRepository.findAll();

        // แปลงข้อมูลจาก Entity ให้เป็น DTO
        return products.stream().map(product -> {
            ProductCatalogDTO dto = new ProductCatalogDTO();
            dto.setImageUrl(product.getImageUrl());
            dto.setTitle(product.getTitle());
            dto.setUnitPrice(product.getUnitPrice());
            return dto;
        }).collect(Collectors.toList());
    }
}