# Step 1: Build the app using Maven and Java 21
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Step 2: Run the app using a lightweight Java 21 server
FROM eclipse-temurin:21-jdk
WORKDIR /app
# Copy the compiled .jar file from Step 1
COPY --from=build /app/target/backend-0.0.1-SNAPSHOT.jar app.jar
# Tell Render we are using port 8080
EXPOSE 8080
# The command to start the app
ENTRYPOINT ["java", "-jar", "app.jar"]