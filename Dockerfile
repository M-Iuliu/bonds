FROM eclipse-temurin:17-jre-jammy

LABEL maintainer="EmiIuliu"

COPY target/bonds-assistant-0.0.1-SNAPSHOT.jar /app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app.jar"]
