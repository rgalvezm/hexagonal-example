package com.example.hexagonal_example.infrastructure.configuration;

import com.example.hexagonal_example.application.port.in.CreateProductUseCase;
import com.example.hexagonal_example.application.port.in.DeleteProductUseCase;
import com.example.hexagonal_example.application.port.in.GetProductUseCase;
import com.example.hexagonal_example.application.port.in.UpdateProductUseCase;
import com.example.hexagonal_example.application.port.out.ProductRepositoryPort;
import com.example.hexagonal_example.application.service.ProductService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {

    @Bean
    public ProductService productService(ProductRepositoryPort productRepositoryPort) {
        return new ProductService(productRepositoryPort);
    }
}
