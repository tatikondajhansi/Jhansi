FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app
COPY pom.xml . COPY common-lib/pom.xml common-lib/ COPY appointment-service/pom.xml appointment-service/
RUN apk add --no-cache maven
COPY common-lib/src common-lib/src COPY appointment-service/src appointment-service/src
RUN mvn -f pom.xml package -pl appointment-service -am -DskipTests -q
FROM eclipse-temurin:21-jre-alpine
COPY --from=builder /app/appointment-service/target/*.jar /app.jar
EXPOSE 8084
ENTRYPOINT ["java","-jar","/app.jar"]
