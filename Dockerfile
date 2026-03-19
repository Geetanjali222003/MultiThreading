# Multi-stage build for Java/Maven project
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /usr/src/app

# Copy and download dependencies
COPY pom.xml .
RUN mvn -B -e -C -T 1C org.apache.maven.plugins:maven-dependency-plugin:3.1.2:go-offline

# Copy source code and build
COPY src ./src
RUN mvn -B -e -T 1C clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:21-jdk
WORKDIR /app

# Copy the built JAR from build stage
COPY --from=build /usr/src/app/target/Core_Java_Assignment-1.0-SNAPSHOT.jar app.jar

# Copy data files required by the application
COPY --from=build /usr/src/app/src/main/resources/data /app/data

# Set the main class to run (update if your main class is different)
ENTRYPOINT ["java", "-cp", "app.jar", "org.assignment.Application"]
