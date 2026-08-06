# API Gateway Architecture & Routing Documentation

## System Architecture

```
┌─────────────────────────────────────────────────────────────────────────┐
│                           Client Applications                            │
└──────────────────────────────────────┬──────────────────────────────────┘
                                       │
                                       │ HTTP Request
                                       ▼
┌─────────────────────────────────────────────────────────────────────────┐
│                         API GATEWAY (Port 8000)                          │
│  ┌──────────────────────────────────────────────────────────────────┐   │
│  │        Spring Cloud Gateway with Routing Configuration           │   │
│  │  ┌────────────────────────────────────────────────────────────┐  │   │
│  │  │   Route Predicates & Filters                              │  │   │
│  │  │  • Path Pattern Matching                                  │  │   │
│  │  │  • CORS Handling                                          │  │   │
│  │  │  • Request/Response Logging                               │  │   │
│  │  │  • Load Balancing (via URI routing)                        │  │   │
│  │  └────────────────────────────────────────────────────────────┘  │   │
│  └──────────────────────────────────────────────────────────────────┘   │
└──────────────────┬──────────────────┬──────────────────┬─────────────────┘
                   │                  │                  │
        Path: /api/accounts/**   Path: /api/transactions/**  Path: /api/notifications/**
                   │                  │                  │
         ┌─────────▼─┐       ┌──────────▼──┐       ┌──────────▼──┐
         │ Account   │       │ Transaction │       │ Notification
         │ Service   │       │   Service   │       │   Service
         │ (8001)    │       │   (8002)    │       │   (8003)
         └───────────┘       └─────────────┘       └─────────────┘
```

## Request Flow

### Example 1: Create Account via API Gateway

1. **Client Request**
   ```
   POST http://localhost:8000/api/accounts
   Content-Type: application/json
   {
     "accountNumber": "ACC001",
     "customerName": "John Doe",
     "balance": 5000.0,
     "accountType": "Savings"
   }
   ```

2. **Gateway Processing**
   - API Gateway receives request on port 8000
   - Route predicates match path pattern `/api/accounts/**`
   - Gateway routes to Account Service on `http://localhost:8001`

3. **Service Processing**
   - Account Service processes the request
   - Creates the account in H2 database
   - Returns response to Gateway

4. **Client Response**
   ```json
   {
     "id": 1,
     "accountNumber": "ACC001",
     "customerName": "John Doe",
     "balance": 5000.0,
     "accountType": "Savings"
   }
   ```

### Example 2: Perform Transaction via API Gateway

1. **Client Request**
   ```
   POST http://localhost:8000/api/transactions/credit/ACC001?amount=1000&description=Salary
   ```

2. **Gateway Processing**
   - Request matches path pattern `/api/transactions/**`
   - Routes to Transaction Service on `http://localhost:8002`

3. **Service Processing**
   - Creates credit transaction
   - Returns transaction record

4. **Response**
   ```json
   {
     "id": 1,
     "accountNumber": "ACC001",
     "transactionType": "CREDIT",
     "amount": 1000.0,
     "transactionDate": "2024-06-24T10:30:00",
     "description": "Salary"
   }
   ```

## Routing Rules (Spring Cloud Gateway)

### Configuration 1: Programmatic (Java Bean)

**File**: `ApiGatewayApplication.java`

```java
@Bean
public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
    return builder.routes()
            // Route to Account Service
            .route("account-service", r -> r
                    .path("/api/accounts/**")
                    .uri("http://localhost:8001"))
            
            // Route to Transaction Service
            .route("transaction-service", r -> r
                    .path("/api/transactions/**")
                    .uri("http://localhost:8002"))
            
            // Route to Notification Service
            .route("notification-service", r -> r
                    .path("/api/notifications/**")
                    .uri("http://localhost:8003"))
            
            .build();
}
```

### Configuration 2: Properties File

**File**: `application.properties`

```properties
# Account Service Routes
spring.cloud.gateway.routes[0].id=account-service
spring.cloud.gateway.routes[0].uri=http://localhost:8001
spring.cloud.gateway.routes[0].predicates[0]=Path=/api/accounts/**

# Transaction Service Routes
spring.cloud.gateway.routes[1].id=transaction-service
spring.cloud.gateway.routes[1].uri=http://localhost:8002
spring.cloud.gateway.routes[1].predicates[0]=Path=/api/transactions/**

# Notification Service Routes
spring.cloud.gateway.routes[2].id=notification-service
spring.cloud.gateway.routes[2].uri=http://localhost:8003
spring.cloud.gateway.routes[2].predicates[0]=Path=/api/notifications/**
```

### Configuration 3: Docker Compose (Service Discovery)

**File**: `application-docker.properties`

For Docker Compose, services communicate via service names instead of localhost:

```properties
# Uses Docker Compose service names
spring.cloud.gateway.routes[0].uri=http://account-service:8001
spring.cloud.gateway.routes[1].uri=http://transaction-service:8002
spring.cloud.gateway.routes[2].uri=http://notification-service:8003
```

## Gateway Features

### 1. Path-Based Routing
- Routes incoming requests based on URL path patterns
- Supports wildcard patterns (e.g., `/api/accounts/**`)

### 2. CORS Support
**File**: `GatewayConfig.java`

```java
@Configuration
public class GatewayConfig implements WebFluxConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("*")
                .allowedMethods("*")
                .allowedHeaders("*");
    }
}
```

- Allows cross-origin requests from any domain
- Supports all HTTP methods and headers

### 3. Request/Response Handling
- **WebFlux**: Non-blocking, reactive request handling
- **Efficient**: Handles multiple concurrent requests efficiently
- **Transparent**: Preserves request/response properties

### 4. Load Balancing
- Multiple URIs can be configured for the same route
- Gateway can distribute requests across multiple instances

## Service Dependencies

### Local Development
```
Client → Gateway (8000)
         ├→ Account Service (8001)
         ├→ Transaction Service (8002)
         └→ Notification Service (8003)
```

### Docker Compose
```
Client → Gateway:8000
         ├→ account-service:8001
         ├→ transaction-service:8002
         └→ notification-service:8003
```

The gateway automatically resolves service hostnames in Docker Compose network.

## Troubleshooting

### Gateway Not Routing Requests
1. Check if all microservices are running
2. Verify port numbers in configuration
3. Check gateway logs: `logging.level.org.springframework.cloud.gateway=DEBUG`

### Service Not Reachable
1. Verify service is listening on correct port
2. Check firewall settings
3. Ensure localhost vs service names are correct (local vs Docker)

### CORS Errors
1. Verify CORS configuration in `GatewayConfig.java`
2. Check browser console for detailed error messages
3. Gateway CORS is pre-configured to allow all origins

## Running with Gateway

### Start All Services
```bash
# Terminal 1: Start Gateway
cd api-gateway
mvn spring-boot:run

# Terminal 2: Start Account Service
cd account-service
mvn spring-boot:run

# Terminal 3: Start Transaction Service
cd transaction-service
mvn spring-boot:run

# Terminal 4: Start Notification Service
cd notification-service
mvn spring-boot:run
```

### Or use Docker Compose
```bash
docker-compose up --build
```

Gateway will be available at: **http://localhost:8000**

All requests should be routed through this address.
