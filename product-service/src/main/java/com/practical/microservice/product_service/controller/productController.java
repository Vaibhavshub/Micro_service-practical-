package com.practical.microservice.product_service.controller;

import com.practical.microservice.product_service.dto.ProductRequest;
import com.practical.microservice.product_service.dto.ProductResponse;
import com.practical.microservice.product_service.service.productService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class productController {

    private final productService productService;

    @PostMapping("/addProduct")
    public ResponseEntity<ProductResponse> addProduct(@RequestBody ProductRequest productRequest) {
        return ResponseEntity.ok().body(productService.addProduct(productRequest));
    }

    @GetMapping("/AllProducts")
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return ResponseEntity.ok().body(productService.getAllProducts());
    }

    @GetMapping("Product/{id}")
    public Optional<ProductResponse> readFood(@PathVariable String id){
        return productService.readFood(id);
    }
}