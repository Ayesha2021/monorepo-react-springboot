FROM maven:3.9-eclipse-temurin-21 AS builder

#working directory in image not container  ,working directory will be created.
WORKDIR /build/app

COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .
RUN chmod +x mvnw && ./mvnw dependency:go-offline -B

COPY src ./src 

RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app
# Upgrade Alpine OS packages (including busybox) to patch OS-level CVEs
RUN apk update && apk upgrade --no-cache

#buildder is the name of command on top line  name of build line
COPY --from=builder /build/app/target/ValidationFM-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]