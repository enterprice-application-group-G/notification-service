package com.ecommerce.notification.dto;

import org.junit.jupiter.api.Test;

import java.io.Serializable;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class OrderMessageTest {

    @Test
    void gettersAndSettersStoreOrderDetails() {
        LocalDateTime timestamp = LocalDateTime.of(2026, 6, 29, 10, 30);
        OrderMessage message = new OrderMessage();

        message.setOrderId(101L);
        message.setCustomerId(202L);
        message.setProductName("Wireless Mouse");
        message.setQuantity(3);
        message.setTimestamp(timestamp);

        assertThat(message.getOrderId()).isEqualTo(101L);
        assertThat(message.getCustomerId()).isEqualTo(202L);
        assertThat(message.getProductName()).isEqualTo("Wireless Mouse");
        assertThat(message.getQuantity()).isEqualTo(3);
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
    }

    @Test
    void implementsSerializableForRabbitMessagePayloads() {
        OrderMessage message = new OrderMessage();

        assertThat(message).isInstanceOf(Serializable.class);
    }

    @Test
    void toStringIncludesAllOrderDetails() {
        LocalDateTime timestamp = LocalDateTime.of(2026, 6, 29, 10, 30);
        OrderMessage message = new OrderMessage();
        message.setOrderId(101L);
        message.setCustomerId(202L);
        message.setProductName("Wireless Mouse");
        message.setQuantity(3);
        message.setTimestamp(timestamp);

        assertThat(message.toString())
                .contains("orderId=101")
                .contains("customerId=202")
                .contains("productName='Wireless Mouse'")
                .contains("quantity=3")
                .contains("timestamp=2026-06-29T10:30");
    }
}
