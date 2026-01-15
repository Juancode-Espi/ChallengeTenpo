# =========================
# Build stage
# =========================
FROM gradle:8.10.2-jdk21 AS build
WORKDIR /home/gradle/project

# Copiamos solo lo necesario primero (mejor cache)
COPY build.gradle settings.gradle gradle.properties* ./
COPY gradle ./gradle
COPY gradlew ./

# Asegurar permisos del wrapper
RUN chmod +x gradlew

# Descargar dependencias
RUN ./gradlew --no-daemon dependencies

# Copiamos el código fuente
COPY src ./src

# Build del jar ejecutable
RUN ./gradlew --no-daemon clean bootJar

# =========================
# Runtime stage
# =========================
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copiamos el jar generado
COPY --from=build /home/gradle/project/build/libs/*.jar app.jar

# Puerto expuesto por Spring Boot
EXPOSE 8080

# Activamos perfil docker
ENV SPRING_PROFILES_ACTIVE=docker

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
