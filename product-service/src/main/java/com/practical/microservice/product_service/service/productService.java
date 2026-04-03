package com.practical.microservice.product_service.service;

import com.practical.microservice.product_service.dto.ProductRequest;
import com.practical.microservice.product_service.dto.ProductResponse;
import com.practical.microservice.product_service.entity.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface productService {
      ProductResponse addProduct(ProductRequest productRequest);

    List<ProductResponse> getAllProducts();

    Optional<ProductResponse> readFood(String id);
}

