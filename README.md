# Bonds Assistant Service

Spring Boot mini-monolith microservice for bond instrument metadata, pricing, and yield calculations.

## Stack

- Java 17
- Spring Boot 3.4.2
- Spring Web, Data JPA, Validation, Security, AOP
- H2 in-memory database
- Swagger/OpenAPI (springdoc)

## Run

```bat
mvnw.cmd spring-boot:run
```

Base URL (context path): `http://localhost:8080/api`

## Swagger & API Docs

**Local (Maven):**
- Swagger UI: `http://localhost:8080/api/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/api/v3/api-docs`
- H2 Console: `http://localhost:8080/api/h2-console`

**Docker (port mapped to 8080):**
- Swagger UI: `http://localhost:8080/api/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/api/v3/api-docs`
- H2 Console: `http://localhost:8080/api/h2-console`

## H2 Database

- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: _(empty)_

## Endpoints

- `POST   /api/bonds/create`
- `GET    /api/bonds/all`
- `GET    /api/bonds/{bondName}`
- `PUT    /api/bonds/update/{bondName}`
- `PATCH  /api/bonds/{bondName}/price`
- `DELETE /api/bonds/{bondName}`

## Docker

### Prerequisites

Build the JAR locally first:

```bat
mvnw.cmd clean package -DskipTests
```

This creates `target/bonds-assistant-0.0.1-SNAPSHOT.jar`.

### Build Docker Image

```bat
docker build -t emiiuliu/bonds:v1 .
```

### Run Container

```bat
docker run -d -p 8080:8080 --name bonds-assistant emiiuliu/bonds:v1
```

Access from host: `http://localhost:8080/api/swagger-ui.html`

#### Custom Port

To expose on a different external port, change the first number:

```bat
docker run -d -p 9000:8080 --name bonds-assistant emiiuliu/bonds:v1
```

Then access: `http://localhost:9000/api/swagger-ui.html`

## Test

```bat
mvnw.cmd test
```

