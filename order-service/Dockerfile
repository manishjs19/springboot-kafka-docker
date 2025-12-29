# Use the official OpenJDK 21 image as the base image
FROM openjdk:21-jdk

# Set the working directory in the container
WORKDIR /app

# Copy the project JAR file into the container
COPY target/order-service.jar order-api.jar

# Expose the port that the application will run on
EXPOSE 8080

# Command to run the application
ENTRYPOINT ["java", "-jar", "order-api.jar"]