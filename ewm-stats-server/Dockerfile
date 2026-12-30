FROM eclipse-temurin:21-jre-alpine AS production
WORKDIR /app
COPY target/stats-server.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
