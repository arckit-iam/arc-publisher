# ── Build stage ────────────────────────────────────────────────────────────────
FROM maven:3.10.0-eclipse-temurin-27 AS build

WORKDIR /build
COPY pom.xml .
COPY src ./src

RUN mvn package -q -DskipTests \
 && mv target/arc-publisher-*.jar target/arc-publisher.jar

# ── Runtime stage ───────────────────────────────────────────────────────────────
FROM eclipse-temurin:25-jre-noble

# Utilisateur non-root
RUN useradd -r appuser
USER appuser

WORKDIR /app

COPY --from=build /build/target/arc-publisher.jar arc-publisher.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "arc-publisher.jar"]
