# ---------- Build stage ----------
FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /usr/src/app

# Copy only pom.xml first to leverage Docker layer cache for dependencies
COPY pom.xml .

# Download dependencies (offline mode) to speed up subsequent builds
RUN mvn -B dependency:go-offline

# Now copy the source code
COPY src ./src

# Package the application (skip tests for faster image builds)
RUN mvn -B package -DskipTests

# Rename the built jar to a fixed name
RUN cp target/*.jar app.jar

# ---------- Runtime stage ----------
FROM eclipse-temurin:17-jre-alpine

WORKDIR /usr/src/app

# Copy the jar from the build stage
COPY --from=build /usr/src/app/app.jar ./app.jar

# Expose the port your app listens on
EXPOSE 8000

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
