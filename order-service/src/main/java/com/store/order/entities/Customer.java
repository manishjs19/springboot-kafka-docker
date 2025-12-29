package com.store.order.entities;

import com.fasterxml.jackson.annotation.JsonView;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonView
public class Customer {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.SEQUENCE)
    @Column(name = "customer_id")  
    private long customerId;

    @Column(name = "customer_name", nullable = false)
    @Size(min = 2, max = 50, message = "Customer name must be between 2 and 50 characters")    
    private String customerName;
    
    @Column(name = "customer_email")
    @Email(message = "Email should be in valid format")    
    private String customerEmail;
    
    @Column(name = "shipping_address")    
    private String shippingAddress;   

}
