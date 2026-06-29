package com.ecommerce.notification.listener;

import com.ecommerce.notification.dto.OrderMessage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(OutputCaptureExtension.class)
class NotificationListenerTest {

    private final NotificationListener listener = new NotificationListener();

    @Test
    void handleOrderMessageLogsNotificationDetails(CapturedOutput output) {
        OrderMessage message = new OrderMessage();
        message.setOrderId(1001L);
        message.setCustomerId(42L);
        message.setProductName("Wireless Mouse");
        message.setQuantity(2);
        message.setTimestamp(LocalDateTime.of(2026, 6, 28, 20, 45));

        listener.handleOrderMessage(message);

        assertThat(output)
                .contains("Received new order message from RabbitMQ")
                .contains("Order ID: 1001")
                .contains("Customer ID: 42")
                .contains("Product: Wireless Mouse (Qty: 2)")
                .contains("Notification sent successfully!");
    }
}
