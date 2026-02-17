FROM openjdk:11-jre-slim

WORKDIR /app

# Copy build outputs
COPY build/libs/drools-excel-*.jar app.jar

# Expose port
EXPOSE 8080

# Run application
ENTRYPOINT ["java", "-jar", "app.jar"]
