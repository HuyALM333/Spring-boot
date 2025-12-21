FROM eclipse-temurin:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy Maven wrapper and pom.xml
COPY .mvn/ .mvn
COPY mvnw pom.xml ./

# Download dependencies
RUN ./mvnw dependency:go-offline

# Copy source code
COPY src ./src

# Build application
RUN ./mvnw clean package -DskipTests

# Expose port
EXPOSE 8081

# Run application
ENTRYPOINT ["java", "-Xmx512m", "-Xms256m", "-jar", "target/My_projectDEMO-0.0.1-SNAPSHOT.jar"]
