FROM openjdk:11-jdk-slim

# Set working directory
WORKDIR /app

# Copy Maven files
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .

# Copy source code
COPY src ./src

# Make Maven wrapper executable
RUN chmod +x mvnw

# Install Maven
RUN apt-get update && apt-get install -y maven

# Build the project
RUN ./mvnw clean compile

# Create reports directory
RUN mkdir -p reports allure-results

# Expose port for Allure report
EXPOSE 8080

# Default command to run tests
CMD ["./mvnw", "test", "allure:report", "allure:serve"]
