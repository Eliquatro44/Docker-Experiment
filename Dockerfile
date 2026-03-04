FROM eclipse-temurin:21
LABEL maintainer="contao@eliquatro.dev"
WORKDIR /app
COPY target/Docker-introducao-0.0.1-SNAPSHOT.jar /app/aula-docker.jar
ENTRYPOINT ["java", "-jar", "aula-docker.jar"]