package com.ecommerce.productservice.services;

import com.ecommerce.productservice.Models.Product;

import java.util.List;

public interface ProductService {
    Product getSingleProduct(Long productId);

    List<Product> getAllProducts();
}
