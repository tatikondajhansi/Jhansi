FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app
COPY pom.xml . COPY common-lib/pom.xml common-lib/ COPY search-service/pom.xml search-service/
RUN apk add --no-cache maven
COPY common-lib/src common-lib/src COPY search-service/src search-service/src
RUN mvn -f pom.xml package -pl search-service -am -DskipTests -q
FROM eclipse-temurin:21-jre-alpine
COPY --from=builder /app/search-service/target/*.jar /app.jar
EXPOSE 8089
ENTRYPOINT ["java","-jar","/app.jar"]
