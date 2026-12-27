# Task API

A Spring Boot REST API for in-memory task management. Requires Java 21.

Run the test suite:

```shell
./gradlew test
```

Start the API:

```shell
./gradlew bootRun
```

The server listens on port `8080` by default. Override it with `SERVER_PORT`.
Task endpoints are under `/api/tasks`; health is available at `/actuator/health`.
