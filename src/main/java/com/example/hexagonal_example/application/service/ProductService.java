package com.example.hexagonal_example.application.service;

import com.example.hexagonal_example.application.port.in.CreateProductUseCase;
import com.example.hexagonal_example.application.port.in.DeleteProductUseCase;
import com.example.hexagonal_example.application.port.in.GetProductUseCase;
import com.example.hexagonal_example.application.port.in.UpdateProductUseCase;
import com.example.hexagonal_example.application.port.out.ProductRepositoryPort;
import com.example.hexagonal_example.domain.model.Product;

import java.util.List;
import java.util.UUID;

public class ProductService implements
        CreateProductUseCase,
        GetProductUseCase,
        UpdateProductUseCase,
        DeleteProductUseCase {

    private final ProductRepositoryPort productRepository;

    public ProductService(ProductRepositoryPort productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product getProduct(UUID id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product updateProduct(UUID id, Product product) {
        Product existing = getProduct(id);
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        return productRepository.save(existing);
    }

    @Override
    public void deleteProduct(UUID id) {
        productRepository.deleteById(id);
    }
}