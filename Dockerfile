# Use official JDK base image
FROM eclipse-temurin:21-jdk

# Create app directory inside container
WORKDIR /app

# Copy build jar to app directory
#COPY build/libs/admin-service-0.0.1-SNAPSHOT-plain.jar  app.jar
COPY build/libs/admin-service.jar app.jar


# Expose port (same as your Spring Boot server.port)
EXPOSE 8084

# Command to run the app
ENTRYPOINT ["java", "-jar", "app.jar"]
