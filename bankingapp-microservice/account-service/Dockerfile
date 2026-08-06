# Build stage
FROM maven:3.8.1-openjdk-17-slim as builder
WORKDIR /app
COPY pom.xml .
COPY account-service account-service
RUN mvn -N install
# common-security build removed
RUN mvn -f account-service/pom.xml clean package -DskipTests

# Runtime stage
FROM amazoncorretto:17
WORKDIR /app
COPY --from=builder /app/account-service/target/*.jar app.jar
EXPOSE 8001
ENTRYPOINT ["java", "-jar", "app.jar"]
