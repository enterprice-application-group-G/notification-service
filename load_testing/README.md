# Notification Service JMeter Load Test

This folder contains a JMeter test plan for the notification service.

## What it tests
- Publishes messages to RabbitMQ
- Uses the same exchange/routing key expected by the notification service

## Before running
1. Start RabbitMQ locally:
   ```powershell
   docker run -d --name ecommerce-rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management
   ```

2. Start the notification service locally:
   ```powershell
   cd notification-service
   .\mvnw.cmd spring-boot:run
   ```

3. Make sure JMeter can use the RabbitMQ Java client library.
   If JMeter shows a class-not-found error for `com.rabbitmq.client.ConnectionFactory`, copy the RabbitMQ Java client jar into the JMeter `lib` folder.

## Open and run in JMeter
1. Open Apache JMeter.
2. Open `notification-service-rabbitmq-load-test.jmx`.
3. Click Run.
4. Review the results in the Summary Report or Results Tree.

## Suggested first values
- Threads: 10
- Ramp-up: 5 seconds
- Loop count: 5
