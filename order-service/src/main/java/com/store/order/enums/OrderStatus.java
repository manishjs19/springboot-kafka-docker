package com.store.order.enums;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum OrderStatus {
    @JsonProperty("RECEIVED")
    ORDER_RECEIVED("RECEIVED"),
    @JsonProperty("PROCESSING")
    ORDER_PROCESSING("PROCESSING"),
    @JsonProperty("COMPLETED")
    ORDER_FULFILLED("COMPLETED"),    
    @JsonProperty("CANCELLED")
    ORDER_CANCELLED("CANCELLED"),
    @JsonProperty("FAILED")
    ORDER_FAILED("FAILED");

    private String status;

    private OrderStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

}
