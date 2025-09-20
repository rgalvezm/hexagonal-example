package com.example.hexagonal_example.application.port.in;

import com.example.hexagonal_example.domain.model.Product;

import java.util.List;
import java.util.UUID;

public interface GetProductUseCase {
    Product getProduct(UUID id);
    List<Product> getAllProducts();
}
