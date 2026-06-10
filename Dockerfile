FROM eclipse-temurin:21
LABEL authors="Deepak pandey"

COPY target/demo-app.jar /usr/app
WORKDIR /usr/app/
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "demo-app.jar"]