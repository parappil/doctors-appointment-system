FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy the admin module jar file
COPY target/*.jar app.jar

# Expose port
EXPOSE 8081

# Create non-root user
RUN addgroup --system admin && \
    adduser --system admin && \
    chown -R admin:admin /app
USER admin

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]