#!/bin/bash

# Build and Run Banking Microservices

echo "Building all microservices..."
mvn clean install -DskipTests

echo "Starting Eureka Server on port 8761..."
cd eureka-server
mvn spring-boot:run &
EUREKA_PID=$!

echo "Starting API Gateway on port 8000..."
cd ../api-gateway
mvn spring-boot:run &
GATEWAY_PID=$!

echo "Starting Account Service on port 8001..."
cd ../account-service
mvn spring-boot:run &
ACCOUNT_PID=$!

echo "Starting Transaction Service on port 8002..."
cd ../transaction-service
mvn spring-boot:run &
TRANSACTION_PID=$!

echo "Starting Notification Service on port 8003..."
cd ../notification-service
mvn spring-boot:run &
NOTIFICATION_PID=$!

echo ""
echo "All services started!"
echo "API Gateway: http://localhost:8000"
echo "Account Service: http://localhost:8001/api/accounts/health"
echo "Transaction Service: http://localhost:8002/api/transactions/health"
echo "Notification Service: http://localhost:8003/api/notifications/health"
echo ""
echo "Press Ctrl+C to stop all services"

# Wait for all background processes
wait $GATEWAY_PID $ACCOUNT_PID $TRANSACTION_PID $NOTIFICATION_PID
