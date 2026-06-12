# =========================
# MAVEN / SPRING BOOT
# =========================

# sterge build-urile vechi + creeaza jar-ul
mvn clean package -DskipTests

# ruleaza aplicatia local fara Docker
java -jar target/nume-aplicatie.jar


# =========================
# DOCKER IMAGE
# =========================

# construieste imagine Docker din Dockerfile
docker build -t emiiuliu/bonds:v1 .

# vezi imaginile locale
docker images

# sau
docker image ls

# sterge imagine
docker rmi emiiuliu/bonds:v1


# =========================
# DOCKER CONTAINER
# =========================

# ruleaza containerul
docker run -p 8080:8080 emiiuliu/bonds:v1

# ruleaza in background
docker run -d -p 8080:8080 emiiuliu/bonds:v1

# vezi containere active
docker ps

# vezi toate containerele (inclusiv oprite)
docker ps -a

# opreste container
docker stop bonds-assistant

# sterge container
docker rm bonds-assistant

# vezi logs
docker logs bonds-assistant

# intra in container
docker exec -it bonds-assistant bash

# daca nu exista bash
docker exec -it bonds-assistant sh


# =========================
# DOCKER COMPOSE
# =========================

# porneste toate serviciile din docker-compose.yml
docker compose up

# porneste in background
docker compose up -d

# rebuild + restart containere
docker compose up --build

# opreste toate serviciile
docker compose down

# vezi logs pentru toate serviciile
docker compose logs

# logs live
docker compose logs -f

# restart servicii
docker compose restart


# =========================
# URL-uri utile
# =========================

# swagger
http://localhost:8080/api/swagger-ui/index.html

# actuator
http://localhost:8080/api/actuator/health

# openapi docs
http://localhost:8080/api/v3/api-docs


# =========================
# FLOW COMPLET MICRO-service
# =========================

# 1. build jar
mvn clean package -DskipTests

# 2. build docker image
docker build -t emiiuliu/bonds:v1 .

# 3. porneste toate microserviciile
docker compose up -d

# 4. verifica containere
docker ps

# 5. verifica logs daca exista probleme
docker logs bonds-assistant