FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app
COPY pom.xml . COPY common-lib/pom.xml common-lib/ COPY doctor-service/pom.xml doctor-service/
RUN apk add --no-cache maven
COPY common-lib/src common-lib/src COPY doctor-service/src doctor-service/src
RUN mvn -f pom.xml package -pl doctor-service -am -DskipTests -q
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=builder /app/doctor-service/target/*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java","-jar","app.jar"]
