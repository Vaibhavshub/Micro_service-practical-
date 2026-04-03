package com.practical.microservice.product_service.service.Impl;

import com.practical.microservice.product_service.dto.ProductRequest;
import com.practical.microservice.product_service.dto.ProductResponse;
import com.practical.microservice.product_service.entity.Product;
import com.practical.microservice.product_service.mapper.mapper;
import com.practical.microservice.product_service.repository.ProductRepository;
import com.practical.microservice.product_service.service.productService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class productServiceImpl implements productService {

    private final ProductRepository productrepository;
    private final mapper mapper;


    public ProductResponse addProduct(ProductRequest productRequest) {
        Product product = mapper.requestToEntity(productRequest);
        productrepository.save(product);
        return mapper.entityToResponse(product);
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        List<Product> list=productrepository.findAll();
        return list.stream()
                .map(mapper::entityToResponse)
                .collect(Collectors.toList());

    }

    @Override
    public Optional<ProductResponse> readFood(String id) {
        productrepository.findById(id);
        return Optional.ofNullable(mapper.entityToResponse(productrepository.findById(id).get()));
    }
}
