# syntax=docker/dockerfile:1

ARG JAVA_VERSION=21
ARG ALPINE_VERSION=3.24

# ------------------------------------------
# Stage 1: власний Java runtime через jlink
# ------------------------------------------
FROM amazoncorretto:${JAVA_VERSION}-alpine AS runtime-builder

RUN apk add --no-cache binutils

RUN jlink \
    --module-path "${JAVA_HOME}/jmods" \
    --add-modules ALL-MODULE-PATH \
    --strip-debug \
    --no-man-pages \
    --no-header-files \
    --compress=2 \
    --output /opt/java-runtime

# ------------------------------------------
# Stage 2: образ застосунку
# ------------------------------------------
FROM alpine:${ALPINE_VERSION}

LABEL org.opencontainers.image.title="library-api" \
      org.opencontainers.image.description="REST API бібліотеки (ПР6, варіант 1)" \
      org.opencontainers.image.authors="Oleh Bondarenko"

ENV USER_ID=app
ENV JAVA_HOME=/opt/java-runtime
ENV PATH="${JAVA_HOME}/bin:${PATH}"
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75.0"

RUN apk add --no-cache ca-certificates libstdc++ \
    && mkdir -p /app \
    && addgroup --system ${USER_ID} \
    && adduser --system --ingroup ${USER_ID} ${USER_ID} \
    && chown -R ${USER_ID}:${USER_ID} /app

COPY --from=runtime-builder /opt/java-runtime /opt/java-runtime

WORKDIR /app

# Після .dockerignore у target/libs має залишитися рівно один JAR
COPY --chown=app:app ./target/libs/*.jar /app/api.jar

USER app:app

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
  CMD wget -qO- http://127.0.0.1:8080/actuator/health || exit 1

ENTRYPOINT ["java", "-jar", "/app/api.jar"]
