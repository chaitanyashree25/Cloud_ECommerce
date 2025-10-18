package com.cloudkart.product_service.controller;

import com.cloudkart.product_service.dto.ProductRequest;
import com.cloudkart.product_service.dto.ProductResponse;
import com.cloudkart.product_service.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    ProductService productService;

    @Autowired
    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @PostMapping
    public String saveProduct(@Valid @RequestBody ProductRequest request){
        return productService.saveProduct(request);
    }

    @GetMapping
    public List<ProductResponse> getAllProducts(){
        return productService.getAllProducts();
    }
}
