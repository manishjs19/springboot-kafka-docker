package com.store.order.message;

import java.util.concurrent.CompletableFuture;

import org.apache.kafka.clients.producer.RecordMetadata;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

    @Autowired
    KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String message) {
        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send("my-topic", message);

        future.thenAccept(success -> {
            RecordMetadata recordMetadata = success.getRecordMetadata();
            System.out.println("Message sent to partition " + recordMetadata.partition() + " with offset "
                    + recordMetadata.offset());
        }).exceptionally(failure -> {
            System.err.println("Failed to send message: " + failure.getMessage());
            return null;
        });
    }
}