# Build stage
FROM maven:3.8.1-openjdk-17-slim as builder
WORKDIR /app
COPY pom.xml .
COPY eureka-server eureka-server
RUN mvn -N install
# common-security build removed
RUN mvn -f eureka-server/pom.xml clean package -DskipTests

# Runtime stage
FROM amazoncorretto:17
WORKDIR /app
COPY --from=builder /app/eureka-server/target/*.jar app.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "app.jar"]
