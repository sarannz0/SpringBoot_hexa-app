package com.sara.hexa_app_practica.domain.product.ports;

import java.util.List;
import java.util.Optional;

import com.sara.hexa_app_practica.domain.product.model.Product;

public interface ProductRepositoryPort {
    List<Product> findAll();
    Optional<Product> findById(Long id);
    Product save(Product product);
    Optional<Product> update(Long id, Product product);
    Optional<Product> deleteById(Long id);
}