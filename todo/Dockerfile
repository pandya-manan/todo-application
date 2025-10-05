# Use OpenJDK 21 as base image
FROM eclipse-temurin:21-jdk-jammy

# Set working directory inside container
WORKDIR /app

# Copy the Spring Boot jar into the container
COPY target/todo-0.0.1-SNAPSHOT.jar app.jar

# Expose port 9100
EXPOSE 9100

# Run the Spring Boot app
ENTRYPOINT ["java", "-jar", "app.jar"]
