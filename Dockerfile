FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY target/taskmanager-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-Dspring.profiles.active=docker","-jar","app.jar"]