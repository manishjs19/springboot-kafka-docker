package com.store.order.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.store.order.dao.CustomerRepository;
import com.store.order.dao.OrderRepository;
import com.store.order.dao.ProductRepository;
import com.store.order.entities.Customer;
import com.store.order.entities.Order;
import com.store.order.entities.Product;

@Service
public class OrderService {

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    ProductRepository productRepository;

    @Autowired
    CustomerRepository customerRepository;

    public Order addNewOrder(Order entity) {
        List<Product> orderedProducts = entity.getProducts();
        List<Product> products = new ArrayList<>();
        
        Order order = new Order();
        order.setOrderStatus(entity.getOrderStatus());
        order.setOrderDate(entity.getOrderDate());
        
        orderedProducts.forEach(product -> {
            Product existingProduct = productRepository.findById(product.getProductId()).orElse(null);
            products.add(existingProduct);
        });

        order.setProducts(products);

        Customer customer = customerRepository.findById(entity.getCustomer().getCustomerId()).orElse(null);
        order.setCustomer(customer);

        order.setOrderStatusDetails(entity.getOrderStatusDetails());
        order.setTotalPrice(entity.getTotalPrice());
        return orderRepository.save(order);
    }

    public Order fetchOrderById(String Id) throws Exception {

        Optional<Order> order = orderRepository.findById(Long.parseLong(Id));
        if (order.isPresent()) {
            return order.get();
        } else {
            throw new Exception("Order not found with id: " + Id);
        }  
        
    }

}
