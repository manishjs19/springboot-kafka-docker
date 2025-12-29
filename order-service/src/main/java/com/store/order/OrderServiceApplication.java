package com.store.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderServiceApplication {

	/*
	private KafkaProducer kafkaProducer = null;

    public OrderServiceApplication(KafkaProducer kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }

	@Override
    public void run(String... args) {
        kafkaProducer.sendMessage("Hello, Kafka!");
        System.out.println("Message sent to Kafka topic!");
    }*/

	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class, args);
	}
		

}
