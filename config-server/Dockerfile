# Multi-stage build for Config Server
FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app
COPY pom.xml .
COPY config-server/pom.xml config-server/
COPY common-lib/pom.xml common-lib/
RUN apk add --no-cache maven
COPY config-server/src config-server/src
COPY common-lib/src common-lib/src
RUN mvn -f pom.xml package -pl config-server -am -DskipTests -q

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN addgroup -S healthcare && adduser -S healthcare -G healthcare
USER healthcare
COPY --from=builder /app/config-server/target/*.jar app.jar
EXPOSE 8888
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s \
  CMD wget -qO- http://localhost:8888/actuator/health || exit 1
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-jar", "app.jar"]
