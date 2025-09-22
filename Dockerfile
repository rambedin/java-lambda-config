FROM alpine:latest

USER root

ENV TZ=GMT

RUN apk --update add openjdk11
RUN apk update && apk add ca-certificates
RUN apk add --no-cache tzdata
RUN rm -rf /var/cache/apk/*
RUN apk --update add openssl

COPY src/main/resources/application.properties application.properties

RUN update-ca-certificares

RUN apk add --no-cache fontconfig ttf-dejavu

COPY app/*.jar app/app.jar

EXPOSE 8085

ENTRYPOINT ["java", "-Djava.security.egd=file:/dev/./urandom", "-jar", "app/app.jar"]