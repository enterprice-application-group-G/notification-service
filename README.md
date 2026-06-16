# Notification Service

The Notification Service is an event-driven microservice that asynchronously processes events from the e-commerce platform.

## Tech Stack
* Java 17
* Spring Boot 3.5.0
* RabbitMQ (AMQP)

## Features
* **Order Notifications**: Listens to the RabbitMQ `order_queue`. Whenever a new order is placed, it receives the event payload and processes a mock notification to the customer.

## Running Locally

1. **Dependencies**:
   This service relies on **RabbitMQ** being available on `localhost:5672`. You can spin up RabbitMQ using the `compose.yaml` file located in the `order-service` repository.

2. **Run the application**:
   ```bash
   ./mvnw spring-boot:run
   ```

As soon as the service boots up, it will connect to RabbitMQ and begin consuming any pending messages in the queue.
