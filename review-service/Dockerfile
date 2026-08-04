FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app
COPY pom.xml . COPY common-lib/pom.xml common-lib/ COPY review-service/pom.xml review-service/
RUN apk add --no-cache maven
COPY common-lib/src common-lib/src COPY review-service/src review-service/src
RUN mvn -f pom.xml package -pl review-service -am -DskipTests -q
FROM eclipse-temurin:21-jre-alpine
COPY --from=builder /app/review-service/target/*.jar /app.jar
EXPOSE 8088
ENTRYPOINT ["java","-jar","/app.jar"]
