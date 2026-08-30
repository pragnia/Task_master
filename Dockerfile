FROM openjdk:17-jdk-slim

WORKDIR /app

# Copy Maven build artifacts
COPY target/task-management-system-1.0.0.jar app.jar

# Expose port
EXPOSE 8080

# Set environment variables
ENV SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/task_db
ENV SPRING_DATASOURCE_USERNAME=postgres
ENV SPRING_DATASOURCE_PASSWORD=postgres
ENV JWT_SECRET=your-secret-key-change-this-in-production-environment-at-least-256-bits-long

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
