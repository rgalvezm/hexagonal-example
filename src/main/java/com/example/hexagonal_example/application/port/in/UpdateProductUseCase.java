package com.example.hexagonal_example.application.port.in;

import com.example.hexagonal_example.domain.model.Product;

import java.util.UUID;

public interface UpdateProductUseCase {
    Product updateProduct(UUID id, Product product);
}