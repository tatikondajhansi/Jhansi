FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app
COPY pom.xml . COPY common-lib/pom.xml common-lib/ COPY prescription-service/pom.xml prescription-service/
RUN apk add --no-cache maven
COPY common-lib/src common-lib/src COPY prescription-service/src prescription-service/src
RUN mvn -f pom.xml package -pl prescription-service -am -DskipTests -q
FROM eclipse-temurin:21-jre-alpine
COPY --from=builder /app/prescription-service/target/*.jar /app.jar
EXPOSE 8087
ENTRYPOINT ["java","-jar","/app.jar"]
