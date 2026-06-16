package com.ecommerce.notification.listener;

import com.ecommerce.notification.config.RabbitMQConfig;
import com.ecommerce.notification.dto.OrderMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationListener {

    private static final Logger logger = LoggerFactory.getLogger(NotificationListener.class);

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void handleOrderMessage(OrderMessage message) {
        logger.info("--------------------------------------------------");
        logger.info("Received new order message from RabbitMQ");
        logger.info("Order ID: {}", message.getOrderId());
        logger.info("Customer ID: {}", message.getCustomerId());
        logger.info("Product: {} (Qty: {})", message.getProductName(), message.getQuantity());
        logger.info("Timestamp: {}", message.getTimestamp());
        logger.info("--------------------------------------------------");
        logger.info("Sending mock notification to Customer {} for Order {}...", message.getCustomerId(), message.getOrderId());
        logger.info("Notification sent successfully!");
        logger.info("--------------------------------------------------");
    }
}
