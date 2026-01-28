package com.sara.hexa_app_practica.application.services;

import java.util.List;
import java.util.Optional;

import com.sara.hexa_app_practica.domain.product.model.Product;
import com.sara.hexa_app_practica.domain.product.ports.ProductRepositoryPort;

public class ProductService {
    private final ProductRepositoryPort repository;

    public ProductService(ProductRepositoryPort repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return (List<Product>) repository.findAll(); 
    }

    public Optional<Product> findById(Long id) {
        return repository.findById(id);
    }

    public Product save(Product product) {
        return repository.save(product);
    }

    public Product create(Product product) {
        return repository.save(product);
    }

    public List<Product> list() {
        return repository.findAll();
    }

    public Optional<Product> update(Long id, Product product) {
        return repository.findById(id)
            .map(existing -> {
                Product updated = new Product(
                    existing.getId(),
                    product.getName(),
                    product.getPrice()
                );
                return repository.save(updated);
            });

     }

    public Optional<Product> delete(Long id) {
        return repository.findById(id)
            .map(product -> {
                repository.deleteById(id);
                return product;
            });

    }
}