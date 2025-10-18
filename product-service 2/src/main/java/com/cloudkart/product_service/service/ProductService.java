package com.cloudkart.product_service.service;

import com.cloudkart.product_service.dto.ProductRequest;
import com.cloudkart.product_service.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    public String saveProduct(ProductRequest request);

    public List<ProductResponse> getAllProducts();
}
