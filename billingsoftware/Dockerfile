#Etapa 1: Construccion del JAR
#Dockerfile esta dividido en dos capas 

FROM maven:4.0.0-openjdk-21 AS build

WORKDIR /app

COPY pom.xml /

RUN mvn dependency:go-offline

COPY src ./src

RUN mvn clean package -DskipTests

RUN ls -la/app/target

FROM openjdk:21-jdk-buster

WORKDIR /app

COPY --from=build /app/target/billingsoftware-0.0.1-SNAPSHOT.jar /app/billingsoftware.jar

EXPOSE 8080

ENTRYPOINT [ "java","-jar","/app/billingsoftware.jar" ]