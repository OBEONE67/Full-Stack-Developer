package com.storemesh.backend.controller;

import com.storemesh.backend.dto.ProductCatalogDTO;
import com.storemesh.backend.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@CrossOrigin(origins = "*") // อนุญาตให้ Front-end เรียกใช้ API ได้
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // สร้าง API แบบ GET
    @GetMapping
    public ResponseEntity<List<ProductCatalogDTO>> getProducts() {
        List<ProductCatalogDTO> catalog = productService.getProductCatalog();
        return ResponseEntity.ok(catalog);
    }
}