# Banking App Docker Compose Setup

## Project Overview

This repository provides a full-stack banking microservices environment using Docker Compose.

The stack includes the following Spring Boot application services:
- **Eureka Server** – service discovery and registration
- **API Gateway** – Spring Cloud Gateway for routing requests to backend services
- **Account Service** – manages customer bank accounts
- **Transaction Service** – handles debit, credit, and transaction history
- **Notification Service** – sends notifications based on account and transaction events

External infrastructure tools included in the stack:
- **MongoDB** – persistent document database
- **Redis** – cache and session store
- **Zookeeper** – coordination for Kafka
- **Kafka** – event streaming and messaging
- **Zipkin** – distributed tracing
- **Prometheus** – metrics collection
- **Grafana** – dashboard and monitoring visualization
- **Elasticsearch** – log storage and search
- **Kibana** – log visualization and analytics

### Purpose
A complete banking application environment with service discovery, tracing, monitoring, and centralized logging.

## Prerequisites

- Docker installed
- Docker Compose installed
- Recommended system resources:
  - CPU: 4+ cores
  - RAM: 8+ GB (12+ GB recommended for Elasticsearch/Kafka stacks)
  - Disk: 20+ GB free space for images and persistent volumes

## How to Run

To start the full stack:

```bash
docker compose up -d
```

To stop and remove containers:

```bash
docker compose down
```

### Persistent Data
Docker volumes are defined in `docker-compose.yml` for:
- MongoDB
- Redis
- Kafka
- Grafana
- Elasticsearch

This preserves data across container restarts.

## Accessing Application Services

- Eureka Dashboard → `http://localhost:8761`
- API Gateway → `http://localhost:8000`
- Account Service → `http://localhost:8001`
- Transaction Service → `http://localhost:8002`
- Notification Service → `http://localhost:8003`

## Authentication and Token Generation

The API Gateway exposes a login endpoint that issues a JWT token for authenticated access to protected services.

### Login endpoint

- Method: `POST`
- URL: `http://localhost:8000/login`

### Request body

```json
{
  "username": "admin",
  "password": "password"
}
```

You can also use:

```json
{
  "username": "user",
  "password": "password"
}
```

### Steps

1. Start the services using Docker Compose.
2. Send a `POST` request to `http://localhost:8000/login` with the JSON body above.
3. If the credentials are valid, the gateway returns a JWT token in the response body:

```json
{
  "token": "<jwt-token>"
}
```

4. Copy the token and use it in the `Authorization` header for protected requests:

```http
Authorization: Bearer <jwt-token>
```

Example with `curl`:

```bash
curl -X POST http://localhost:8000/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"password"}'
```

## Rebuild and Redeploy a Single Service

This project supports rebuilding and redeploying only the microservice that changed.

1. Build `common-security` once so it is available in the local Maven repository from the repository root:

```bash
cd bankingapp-microservice
mvn -f common-security/pom.xml clean install
```

2. Rebuild only the changed service image:

```bash
docker compose build api-gateway
```

3. Restart only that service container, leaving other running containers untouched:

```bash
docker compose up -d api-gateway
```

4. For another service, use the same pattern:

```bash
docker compose build account-service && docker compose up -d account-service
```

This workflow ensures that `docker compose build <service-name>` rebuilds only the named service image and `docker compose up -d <service-name>` updates only that container.

## Accessing External Tools

- MongoDB → `mongodb://localhost:27017`
  - Use MongoDB Compass or:
    ```bash
docker exec -it mongodb mongosh
```
- Redis → `redis-cli -h localhost -p 6379`
- Kafka → `localhost:9092`
  - Use Kafka console tools to produce and consume messages
- Zipkin → `http://localhost:9411`
- Prometheus → `http://localhost:9090`
- Grafana → `http://localhost:3000`
  - Default login: `admin` / `admin`
- Elasticsearch → `http://localhost:9200`
- Kibana → `http://localhost:5601`

## Monitoring & Logs

- **Prometheus** scrapes metrics from Spring Boot Actuator endpoints on the microservices.
- **Grafana** visualizes metrics using Prometheus as a datasource.
- **Zipkin** displays distributed traces for microservice interactions.
- **Elasticsearch** stores logs and search indexes.
- **Kibana** provides log exploration and analytics.

## Data Persistence

The Compose stack includes Docker volumes for durable storage:
- `mongodb-data`
- `redis-data`
- `kafka-data`
- `grafana-data`
- `elasticsearch-data`

These volumes keep data persistent across container restarts and recreation.

## Production Notes

- All services use `restart: always` for resilience.
- Resource limits are configured to avoid unbounded container consumption.
- Elasticsearch and Kafka require sufficient memory and CPU; ensure your host can support them.
- If deploying outside `localhost`, adjust environment variables and advertised hostnames in `docker-compose.yml`.

## Helpful Commands

Start the stack:
```bash
docker compose up -d
```

View logs:
```bash
docker compose logs -f
```

Stop the stack:
```bash
docker compose down
```

Remove volumes (destructive):
```bash
docker compose down -v
```

## Developer Notes

Application services connect to external tools by container hostname, for example:
- MongoDB: `mongodb`
- Redis: `redis`
- Kafka: `kafka`
- Zipkin: `zipkin`

Example Spring Boot environment variables in `docker-compose.yml`:
- `SPRING_DATA_MONGODB_URI=mongodb://mongodb:27017/banking`
- `SPRING_REDIS_HOST=redis`
- `SPRING_REDIS_PORT=6379`
- `SPRING_KAFKA_BOOTSTRAP_SERVERS=kafka:9092`
- `SPRING_ZIPKIN_BASE_URL=http://zipkin:9411`

This README gives developers a clear path to run, monitor, and debug the stack using Docker Compose.

## Inter-service communication and resilience

The transaction service now uses a load-balanced `RestTemplate` bean to call the account service by logical service name instead of a hard-coded URL. The outbound call is protected with:

- `@LoadBalanced` `RestTemplate` for discovery-based routing via Eureka
- retry support with exponential backoff
- connection/read timeouts
- exception handling for `HttpClientErrorException` and `ResourceAccessException`

Example call:

```text
http://account-service/api/accounts/{accountNumber}/updateBalance?amount={amount}
```

Configuration:

```properties
app.rest-template.connect-timeout-ms=2000
app.rest-template.read-timeout-ms=3000
app.retry.max-attempts=3
spring.cloud.loadbalancer.retry.enabled=true
```

## Project Structure

```
bankingapp-microservice/
├── eureka-server/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/banking/eureka/
│   │   │   │   └── EurekaServerApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
│
├── api-gateway/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/banking/gateway/
│   │   │   │   ├── config/
│   │   │   │   │   └── GatewayConfig.java
│   │   │   │   └── ApiGatewayApplication.java
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── application-docker.properties
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
│
├── account-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/banking/account/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   └── AccountServiceApplication.java
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── application-docker.properties
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
│
├── transaction-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/banking/transaction/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   └── TransactionServiceApplication.java
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── application-docker.properties
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
│
├── notification-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/banking/notification/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── model/
│   │   │   │   └── NotificationServiceApplication.java
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── application-docker.properties
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
│
├── pom.xml (parent)
├── docker-compose.yml
├── start-services.bat
├── start-services.sh
├── README.md
└── .gitignore
```

## API Gateway Routing Logic

The API Gateway uses Spring Cloud Gateway to route requests to appropriate microservices. The routing rules are configured in `application.properties` and programmatically in the main application class.

### Routing Configuration

| Path Pattern | Target Service | Port |
|---|---|---|
| `/api/accounts/**` | Account Service | 8001 |
| `/api/transactions/**` | Transaction Service | 8002 |
| `/api/notifications/**` | Notification Service | 8003 |

### How It Works

1. **Request Reception**: All client requests come to the API Gateway at `http://localhost:8000`
2. **Path Matching**: Gateway matches the request path against configured route patterns
3. **Service Routing**: Based on the pattern match, the request is forwarded to the appropriate microservice
4. **Response Forwarding**: The response from the microservice is sent back to the client

### Configuration Methods

The API Gateway supports two configuration methods:

#### 1. Programmatic Configuration (ApiGatewayApplication.java)
```java
@Bean
public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
    return builder.routes()
            .route("account-service", r -> r
                    .path("/api/accounts/**")
                    .uri("http://localhost:8001"))
            .build();
}
```

#### 2. Properties File Configuration (application.properties)
```properties
spring.cloud.gateway.routes[0].id=account-service
spring.cloud.gateway.routes[0].uri=http://localhost:8001
spring.cloud.gateway.routes[0].predicates[0]=Path=/api/accounts/**
```

## Notes

- **API Gateway** is the entry point for all client requests (Port 8000)
- Each service uses an in-memory H2 database for simplicity
- Services are independent and can be scaled separately
- Ports are configured as: Gateway (8000), Account (8001), Transaction (8002), Notification (8003)
- Gateway uses Spring Cloud Gateway for intelligent request routing
- CORS is enabled on the gateway for cross-origin requests
- All services include unit tests
- For Docker Compose, services communicate via service names (e.g., `http://account-service:8001`)
- For local development, services communicate via localhost (e.g., `http://localhost:8001`)

## Future Enhancements

- Add Service Discovery (Eureka)
- Add Config Server for centralized configuration
- Add inter-service communication (RestTemplate/WebClient)
- Add proper logging and monitoring (ELK Stack)
- Add authentication and authorization (Spring Security, JWT)
- Add real database (PostgreSQL/MySQL)
- Add circuit breaker pattern (Hystrix/Resilience4j)
- Add API rate limiting and throttling
- Add distributed tracing (Sleuth, Zipkin)
