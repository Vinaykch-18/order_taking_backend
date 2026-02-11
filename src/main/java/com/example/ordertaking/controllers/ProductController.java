package com.example.ordertaking.controllers;

import com.example.ordertaking.dto.ApiResponse;
import com.example.ordertaking.entity.Product;
import com.example.ordertaking.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Product>>> getProducts() {

        List<Product> products = productService.getAllProducts();

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Products fetched successfully", products)
        );
    }
}
