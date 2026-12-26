FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app

# Cache dependencies: only re-runs when pom.xml changes
COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY src ./src
RUN mvn -B package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-jre AS runtime
WORKDIR /app

RUN useradd -r -u 1001 appuser
COPY --from=builder /app/target/*.jar app.jar
USER appuser

EXPOSE 8085
ENTRYPOINT ["java", "-jar", "app.jar"]