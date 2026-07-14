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

## Runbook: Config Server + profile-uri

Configuratia pentru profilele `dev`, `qa`, `prod` este externalizata in Config Server, cu fisiere in stil:

- `configserver/common-config.yml`
- `configserver/bonds-assistant-dev.yml`
- `configserver/bonds-assistant-qa.yml`
- `configserver/bonds-assistant-prod.yml`

`common-config.yml` contine setarile comune, iar fisierul specific mediului pastreaza doar valorile care se schimba intre `dev`, `qa` si `prod`.

Cheia de mapare este `spring.application.name=bonds-assistant`, iar in Docker Compose mai este setat si `spring.cloud.config.name=common-config,bonds-assistant` ca sa incarce ambele surse.

### 1) Pornire Config Server

Asigura-te ca serverul de config ruleaza pe `http://localhost:8071` si expune repository-ul GitHub (sau folder-ul local `configserver`) care contine fisierele de mai sus.

### 2) Pornire microserviciu pe profil remote

```bat
mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=dev
```

Pentru celelalte profile, schimba `dev` cu `qa` sau `prod`.

### 3) Fallback controlat pentru local

Implicit, serviciul porneste cu profilul `local` (`SPRING_PROFILES_ACTIVE` default), folosind `src/main/resources/application-local.yml`.

```bat
mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local
```

`spring.config.import=optional:configserver:http://localhost:8071` mentine fallback-ul local chiar daca Config Server nu este disponibil.

### 4) Debugging configuratie

Endpoint-uri actuator utile:

- `GET /api/actuator/health`
- `GET /api/actuator/env`

Pentru refresh distribuit este inclus Spring Cloud Bus (`spring-cloud-starter-bus-amqp`), deci este necesar un broker RabbitMQ in mediile unde se foloseste bus refresh.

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
