package com.store.order.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.store.order.entities.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // This interface will automatically provide CRUD operations for Product entity
    // No need to implement any methods here, Spring Data JPA will handle it

    
} 
