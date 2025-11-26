# Build stage - compile the application
FROM eclipse-temurin:17-jdk as build
WORKDIR /app

COPY . .
RUN ./mvnw clean package -DskipTests

# Run stage - run the built jar
FROM eclipse-temurin:17-jdk
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
