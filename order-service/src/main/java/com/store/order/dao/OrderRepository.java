package com.store.order.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.store.order.entities.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    
} 
