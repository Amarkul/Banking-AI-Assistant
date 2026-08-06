# Build stage
FROM maven:3.8.1-openjdk-17-slim as builder
WORKDIR /app
COPY pom.xml .
COPY transaction-service transaction-service
RUN mvn -N install
# common-security build removed
RUN mvn -f transaction-service/pom.xml clean package -DskipTests

# Runtime stage
FROM amazoncorretto:17
WORKDIR /app
COPY --from=builder /app/transaction-service/target/*.jar app.jar
EXPOSE 8002
ENTRYPOINT ["java", "-jar", "app.jar"]
