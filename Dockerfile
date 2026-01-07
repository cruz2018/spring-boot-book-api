# Use an official OpenJDK runtime as a parent image
FROM openjdk:17-jdk-slim
VOLUME /tmp
COPY target/book-api-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
