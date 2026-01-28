package com.sara.hexa_app_practica.infrastructure.adapter.out.product.repositories;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.sara.hexa_app_practica.domain.product.model.Product;
import com.sara.hexa_app_practica.domain.product.ports.ProductRepositoryPort;
import com.sara.hexa_app_practica.infrastructure.adapter.out.product.entities.ProductEntity;

public class ProductRepositoryAdapter implements ProductRepositoryPort{

    private final JpaProductRepository jpaRepository;

    public ProductRepositoryAdapter(JpaProductRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }


    @Override
    public List<Product> findAll() {
        return jpaRepository.findAll()
        .stream()
        .map(this::toDomain)
        .collect(Collectors.toList());
    }

    @Override
    public Optional<Product> findById(Long id) {
       return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Product save(Product product) {
        ProductEntity entity = toEntity(product);
        ProductEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
       
    }

    @Override
    public Optional<Product> update(Long id, Product product) {
        return jpaRepository.findById(id)
        .map(entity -> {
            entity.setName(product.getName());
            entity.setPrice((product.getPrice()));
            entity.setDescription(product.getDescription());
            return toDomain(jpaRepository.save(entity));
        });
    }

    @Override
    public Optional<Product> deleteById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    private Product toDomain(ProductEntity entity) {
        Product product = new Product(entity.getId(), entity.getName(), entity.getPrice());
        product.setDescription(entity.getDescription());
        return product;
    }

    private ProductEntity toEntity(Product product) {
        ProductEntity entity = new ProductEntity();
        entity.setId(product.getId());
        entity.setName(product.getName());
        entity.setPrice(product.getPrice());
        entity.setDescription(product.getDescription());
        return entity;
    }
    
}
