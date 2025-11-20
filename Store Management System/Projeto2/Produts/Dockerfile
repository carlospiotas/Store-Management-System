FROM openjdk:17
ADD target/ACME-0.0.1-SNAPSHOT.jar products_service.jar
ENTRYPOINT ["java", "-jar", "products_service.jar", "--spring.config.name=application"]
CMD ["--name", "products_service"]