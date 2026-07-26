# syntax=docker/dockerfile:1

# ---------- Stage 1: Build the WAR with Maven ----------
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /build
COPY pom.xml .
# Warm the dependency cache in its own layer
RUN mvn -B dependency:go-offline || true
COPY src ./src
RUN mvn -B clean package -DskipTests

# ---------- Stage 2: Run on Tomcat 9 ----------
FROM tomcat:9.0-jdk17-temurin
LABEL maintainer="library-management-system"

# Remove default Tomcat sample apps and ensure curl is available for HEALTHCHECK
RUN rm -rf /usr/local/tomcat/webapps/* \
    && apt-get update \
    && apt-get install -y --no-install-recommends curl \
    && rm -rf /var/lib/apt/lists/*

COPY --from=build /build/target/library-management-system.war /usr/local/tomcat/webapps/ROOT.war

ENV DB_HOST=mysql \
    DB_PORT=3306 \
    DB_NAME=library_db \
    DB_USERNAME=root \
    DB_PASSWORD=root \
    CATALINA_OPTS="-Xms256m -Xmx512m"

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=5s --start-period=60s --retries=3 \
    CMD curl -f http://localhost:8080/login || exit 1

CMD ["catalina.sh", "run"]
