package com.practical.microservice.product_service.mapper;

import com.practical.microservice.product_service.dto.ProductRequest;
import com.practical.microservice.product_service.dto.ProductResponse;
import com.practical.microservice.product_service.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class mapper {
    public Product requestToEntity(ProductRequest productRequest) {
      return Product.builder()
               .name(productRequest.getName())
               .price(productRequest.getPrice())
               .quantity(productRequest.getQuantity())
               .category(productRequest.getCategory())
               .build();

    }

    public ProductResponse entityToResponse(Product product) {
        return ProductResponse.builder()
                .productId(product.getId())
                .productName(product.getName())
                .productPrice(product.getPrice())
                .productQuantity(product.getQuantity())
                .build();
    }
}
