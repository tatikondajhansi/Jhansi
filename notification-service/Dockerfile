FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app
COPY pom.xml . COPY common-lib/pom.xml common-lib/ COPY notification-service/pom.xml notification-service/
RUN apk add --no-cache maven
COPY common-lib/src common-lib/src COPY notification-service/src notification-service/src
RUN mvn -f pom.xml package -pl notification-service -am -DskipTests -q
FROM eclipse-temurin:21-jre-alpine
COPY --from=builder /app/notification-service/target/*.jar /app.jar
EXPOSE 8086
ENTRYPOINT ["java","-jar","/app.jar"]
