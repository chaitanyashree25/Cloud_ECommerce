package com.cloudkart.user_service.client;

import com.cloudkart.user_service.dto.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/api/products")
    public List<ProductResponse> getAllProducts();
}
