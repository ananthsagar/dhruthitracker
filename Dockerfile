# Start from OpenJDK 17
FROM openjdk:17-jdk-slim

# Set work directory
WORKDIR /app

# Copy the built jar into the container
COPY target/tracker-0.0.1-SNAPSHOT.jar app.jar

# Expose port (the same port Spring Boot will run on)
EXPOSE 8080

# Run the jar
ENTRYPOINT ["java","-jar","app.jar"]