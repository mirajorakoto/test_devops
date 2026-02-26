# ── Stage 1 : Compilation Maven ──────────────────
FROM maven:3.9.5-eclipse-temurin-17 AS builder
WORKDIR /app

# Cache des dépendances
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Build du projet
COPY src ./src
RUN mvn clean package -DskipTests -B

# ── Stage 2 : Image légère ────────────────────────
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Utilisateur non-root (sécurité)
RUN addgroup -S app && adduser -S app -G app
USER app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]