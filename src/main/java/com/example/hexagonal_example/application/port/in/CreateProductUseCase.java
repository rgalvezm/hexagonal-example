package com.example.hexagonal_example.application.port.in;

import com.example.hexagonal_example.domain.model.Product;

public interface CreateProductUseCase {
    Product createProduct(Product product);
}
