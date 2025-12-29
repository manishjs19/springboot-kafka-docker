package com.store.order.enums;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class OrderStatusConverter implements AttributeConverter<OrderStatus, String> {

    @Override
    public String convertToDatabaseColumn(OrderStatus orderStatus) {
        if (orderStatus == null) {
            return null;
        }
        return orderStatus.getStatus();
    }

    @Override
    public OrderStatus convertToEntityAttribute(String status) {
        if (status == null) {
            return null;
        }
        for (OrderStatus os : OrderStatus.values()) {
            if (os.getStatus().equals(status)) {
                return os;
            }
        }
        throw new IllegalArgumentException("Unknown status: " + status);
    }
}
