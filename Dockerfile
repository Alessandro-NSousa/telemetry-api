# syntax=docker/dockerfile:1
FROM eclipse-temurin:21-jdk-jammy AS builder

WORKDIR /build

COPY --chmod=755 mvnw .
COPY .mvn/ .mvn/
COPY pom.xml .

# Baixa as dependências com cache persistente
RUN --mount=type=cache,target=/root/.m2 \
    ./mvnw dependency:go-offline -B

COPY src/ src/

RUN --mount=type=cache,target=/root/.m2 \
    ./mvnw package -DskipTests -B

FROM eclipse-temurin:21-jre-jammy

WORKDIR /app

RUN groupadd -r spring && useradd -r -g spring spring
USER spring:spring

COPY --from=builder --chown=spring:spring /build/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]