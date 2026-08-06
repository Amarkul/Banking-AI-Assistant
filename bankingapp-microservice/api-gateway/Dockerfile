# Build stage
FROM maven:3.8.1-openjdk-17-slim as builder
WORKDIR /app
COPY pom.xml .
COPY api-gateway api-gateway
RUN mvn -N install
# common-security build removed
RUN mvn -f api-gateway/pom.xml clean package -DskipTests

# Runtime stage
FROM amazoncorretto:17
WORKDIR /app
COPY --from=builder /app/api-gateway/target/*.jar app.jar
EXPOSE 8000
ENTRYPOINT ["java", "-jar", "app.jar"]
