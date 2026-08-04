FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app
COPY pom.xml .
COPY common-lib/pom.xml common-lib/
COPY patient-service/pom.xml patient-service/
RUN apk add --no-cache maven
COPY common-lib/src common-lib/src
COPY patient-service/src patient-service/src
RUN mvn -f pom.xml package -pl patient-service -am -DskipTests -q

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN addgroup -S healthcare && adduser -S healthcare -G healthcare
USER healthcare
COPY --from=builder /app/patient-service/target/*.jar app.jar
EXPOSE 8082
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s \
  CMD wget -qO- http://localhost:8082/actuator/health || exit 1
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-jar", "app.jar"]
