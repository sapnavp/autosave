# docker build -t blk-hacking-ind-sapna-patil .

# Linux base image: Eclipse Temurin JDK 17 (stable LTS, lightweight, secure)
FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app
COPY target/autosave-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 5477

ENTRYPOINT ["java","-jar","app.jar"]