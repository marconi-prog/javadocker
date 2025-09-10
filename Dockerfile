FROM eclipse-temurin:24
LABEL maintainer="contato@docker"
WORKDIR /app
COPY target/javadocker-0.0.1-SNAPSHOT.jar /app/aula-docker.jar
ENTRYPOINT ["java", "-jar", "aula-docker.jar"]