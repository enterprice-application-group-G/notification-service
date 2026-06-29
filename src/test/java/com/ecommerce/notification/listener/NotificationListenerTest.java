package com.ecommerce.notification.listener;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import com.ecommerce.notification.dto.OrderMessage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class NotificationListenerTest {

    private final NotificationListener listener = new NotificationListener();
    private final Logger logger = (Logger) LoggerFactory.getLogger(NotificationListener.class);
    private ListAppender<ILoggingEvent> appender;

    @BeforeEach
    void setUp() {
        appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
    }

    @AfterEach
    void tearDown() {
        logger.detachAppender(appender);
        appender.stop();
    }

    @Test
    void handleOrderMessageLogsOrderDetailsAndNotificationResult() {
        OrderMessage message = new OrderMessage();
        message.setOrderId(101L);
        message.setCustomerId(202L);
        message.setProductName("Wireless Mouse");
        message.setQuantity(3);
        message.setTimestamp(LocalDateTime.of(2026, 6, 29, 10, 30));

        listener.handleOrderMessage(message);

        List<String> logMessages = appender.list.stream()
                .map(ILoggingEvent::getFormattedMessage)
                .toList();

        assertThat(logMessages)
                .contains("Received new order message from RabbitMQ")
                .contains("Order ID: 101")
                .contains("Customer ID: 202")
                .contains("Product: Wireless Mouse (Qty: 3)")
                .contains("Timestamp: 2026-06-29T10:30")
                .contains("Sending mock notification to Customer 202 for Order 101...")
                .contains("Notification sent successfully!");
    }
}
