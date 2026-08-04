FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app
COPY pom.xml . COPY common-lib/pom.xml common-lib/ COPY billing-service/pom.xml billing-service/
RUN apk add --no-cache maven
COPY common-lib/src common-lib/src COPY billing-service/src billing-service/src
RUN mvn -f pom.xml package -pl billing-service -am -DskipTests -q
FROM eclipse-temurin:21-jre-alpine
COPY --from=builder /app/billing-service/target/*.jar /app.jar
EXPOSE 8085
ENTRYPOINT ["java","-jar","/app.jar"]
