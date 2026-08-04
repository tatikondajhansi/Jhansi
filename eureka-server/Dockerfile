FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app
COPY pom.xml .
COPY eureka-server/pom.xml eureka-server/
RUN apk add --no-cache maven
COPY eureka-server/src eureka-server/src
RUN mvn -f pom.xml package -pl eureka-server -am -DskipTests -q

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN addgroup -S healthcare && adduser -S healthcare -G healthcare
USER healthcare
COPY --from=builder /app/eureka-server/target/*.jar app.jar
EXPOSE 8761
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s \
  CMD wget -qO- http://localhost:8761/actuator/health || exit 1
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-jar", "app.jar"]
