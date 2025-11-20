FROM openjdk:17
ADD target/ACME-0.0.1-SNAPSHOT.jar reviews_service.jar
ENTRYPOINT ["java", "-jar", "reviews_service.jar", "--spring.config.name=application"]
CMD ["--name", "reviews_service"]
