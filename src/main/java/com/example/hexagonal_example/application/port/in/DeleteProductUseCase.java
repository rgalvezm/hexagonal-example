package com.example.hexagonal_example.application.port.in;

import java.util.UUID;

public interface DeleteProductUseCase {
    void deleteProduct(UUID id);
}
