package com.example.hexagonal_example.infrastructure.adapter.outbound;

import com.example.hexagonal_example.application.port.out.ProductRepositoryPort;
import com.example.hexagonal_example.domain.model.Product;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class ProductRepositoryAdapter implements ProductRepositoryPort {

    private final ProductJPARepositoryH2 repository;

    public ProductRepositoryAdapter(ProductJPARepositoryH2 repository) {
        this.repository = repository;
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product = new Product(UUID.randomUUID(), product.getName(), product.getDescription(), product.getPrice());
        }
        ProductEntity entity = new ProductEntity(product);
        entity = repository.save(entity);
        return entity.toDomain();
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return repository.findById(id).map(ProductEntity::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return repository.findAll()
                .stream()
                .map(ProductEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }
}
