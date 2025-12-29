package com.store.order.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.store.order.entities.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // This interface will automatically provide CRUD operations for Customer entity
    // No need to implement any methods here, Spring Data JPA will handle it

}
