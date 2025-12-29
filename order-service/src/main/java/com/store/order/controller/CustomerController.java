package com.store.order.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.store.order.dao.CustomerRepository;
import com.store.order.entities.Customer;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/customers")
@Tag(name = "Customer API", description = "API to add and fetch customers")
public class CustomerController {

    @Autowired
    CustomerRepository customerRepository;

    @PostMapping("/add")
    @Operation(summary = "Adds new customer", description = "Add new customer to the database")
    public List<Customer> addNewCustomer(@RequestBody List<Customer> entity) {
        return customerRepository.saveAll(entity);
    }

    @GetMapping
    @Operation(summary = "Fetches all customers", description = "Fetches all customers from the database")    
    public List<Customer> getAllCustomer() {
        Sort sort = Sort.by(
                Sort.Order.asc("customerId"),
                Sort.Order.desc("customerName"));
        return customerRepository.findAll(sort);
    }

}
