FROM openjdk:28-ea-trixie
COPY target/RCart-Product-Service-0.0.1-SNAPSHOT.jar RCart-Product-Service-0.0.1-SNAPSHOT.jar
EXPOSE 8081
ENTRYPOINT [ "java","-jar","/RCart-Product-Service-0.0.1-SNAPSHOT.jar" ]