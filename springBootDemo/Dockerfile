FROM eclipse-temurin:17-jre-alpine
EXPOSE ${SERVER_PORT}
ADD target/springBootDemo-0.0.1-SNAPSHOT.jar myapp.jar
ENTRYPOINT ["java", "-jar", "/myapp.jar", "--spring.profiles.active=${SPRING_PROFILES_ACTIVE}"]