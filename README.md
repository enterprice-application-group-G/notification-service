# Notification Service

The Notification Service is an event-driven microservice that asynchronously processes events from the e-commerce platform.

## Tech Stack
* Java 17
* Spring Boot 3.5.0
* RabbitMQ (AMQP)

## Features
* **Order Notifications**: Listens to the RabbitMQ `order_queue`. Whenever a new order is placed, it receives the event payload and processes a mock notification to the customer.

## Running Locally

1. **Start RabbitMQ**:
   This service relies on RabbitMQ being available locally. If RabbitMQ is not already running, start it with Docker:

   ```bash
   docker run --name ecommerce-rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management
   ```

   The RabbitMQ dashboard will be available at `http://localhost:15672` with username `guest` and password `guest`.

2. **Run the application**:
   ```bash
   ./mvnw spring-boot:run
   ```

As soon as the service boots up, it will connect to RabbitMQ and begin consuming any pending messages in the queue.

## Configuration

The service can be configured with environment variables. Defaults are provided for local development.

| Variable | Default | Description |
| --- | --- | --- |
| `RABBITMQ_HOST` | `localhost` | RabbitMQ host name |
| `RABBITMQ_PORT` | `5672` | RabbitMQ AMQP port |
| `RABBITMQ_USERNAME` | `guest` | RabbitMQ username |
| `RABBITMQ_PASSWORD` | `guest` | RabbitMQ password |
| `ORDER_QUEUE` | `order_queue` | Queue consumed by the notification listener |
| `ORDER_EXCHANGE` | `orders.exchange` | Exchange used for order events |
| `ORDER_ROUTING_KEY` | `orders.created` | Routing key for order-created events |

Example PowerShell run with custom RabbitMQ settings:

```powershell
$env:RABBITMQ_HOST="localhost"
$env:ORDER_QUEUE="orders.created.queue"
.\mvnw.cmd spring-boot:run
```

## Testing

Run the unit tests with:

```bash
./mvnw test
```
