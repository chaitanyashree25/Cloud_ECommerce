package com.cloudkart.product_service.service;

import com.cloudkart.product_service.dto.ProductRequest;
import com.cloudkart.product_service.dto.ProductResponse;
import com.cloudkart.product_service.model.Product;
import com.cloudkart.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    ProductRepository productRepository;

    public String saveProduct(ProductRequest request){
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        productRepository.save(product);
        return "The product is saved";
    }

    public List<ProductResponse> getAllProducts(){
        return productRepository.findAll()
                .stream().map(product -> new ProductResponse(
                        product.getId(),
                        product.getName(),
                        product.getDescription(),
                        product.getPrice()
                )).collect(Collectors.toList());
    }
}
