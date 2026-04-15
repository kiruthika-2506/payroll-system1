FROM eclipse-temurin:17-jdk

# Set working directory
WORKDIR /app

# Copy JAR file from target folder
COPY target/payroll-system-1.0.jar app.jar

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]