package com.sara.hexa_app_practica.infrastructure.adapter.out.product.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sara.hexa_app_practica.infrastructure.adapter.out.product.entities.ProductEntity;



public interface JpaProductRepository extends JpaRepository<ProductEntity, Long>{

}
