@echo off
REM Build and Run Banking Microservices on Windows

echo Building all microservices...
mvn clean install -DskipTests

echo.
echo Starting Eureka Server on port 8761...
start cmd /k "cd eureka-server && mvn spring-boot:run"

echo Starting API Gateway on port 8000...
start cmd /k "cd api-gateway && mvn spring-boot:run"

echo Starting Account Service on port 8001...
start cmd /k "cd account-service && mvn spring-boot:run"

echo Starting Transaction Service on port 8002...
start cmd /k "cd transaction-service && mvn spring-boot:run"

echo Starting Notification Service on port 8003...
start cmd /k "cd notification-service && mvn spring-boot:run"

echo.
echo All services are starting...
echo API Gateway: http://localhost:8000
echo Account Service: http://localhost:8001/api/accounts/health
echo Transaction Service: http://localhost:8002/api/transactions/health
echo Notification Service: http://localhost:8003/api/notifications/health
pause
