package com.store.order.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.store.order.dao.CustomerRepository;
import com.store.order.dao.OrderRepository;
import com.store.order.dao.ProductRepository;
import com.store.order.entities.Customer;
import com.store.order.entities.Order;
import com.store.order.entities.Product;
import com.store.order.message.KafkaProducer;
import com.store.order.service.OrderService;


@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @Autowired
    OrderService orderService;

    @Autowired
    KafkaProducer kafkaProducer;

    @PostMapping("/addOrder")
    public Order addNewOrder(@RequestBody Order newOrder) {
        Order order = orderService.addNewOrder(newOrder);
        //kafkaProducer.sendMessage("New order created with ID: " + order.getOrderId());
        return order;
    }

    @GetMapping("/{id}")
    public Order fetchOrderById(@PathVariable String id) throws Exception {
        Order order = orderService.fetchOrderById(id);
        return order;        
    }

    

}
