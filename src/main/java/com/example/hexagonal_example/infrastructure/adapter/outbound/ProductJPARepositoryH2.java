package com.example.hexagonal_example.infrastructure.adapter.outbound;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductJPARepositoryH2 extends JpaRepository<ProductEntity, UUID> {
}
