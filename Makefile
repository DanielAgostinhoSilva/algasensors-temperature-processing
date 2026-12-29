GRADLEW := ./gradlew
COMPOSE := docker compose -f dev/docker-compose.yaml

.PHONY: build test clean run docker-build docker-up docker-down docker-restart docker-logs

build:
	$(GRADLEW) clean bootJar -x test

test:
	$(GRADLEW) test

clean:
	$(GRADLEW) clean

run:
	$(GRADLEW) bootRun

docker-build:
	$(COMPOSE) build

docker-up:
	$(COMPOSE) up -d

docker-down:
	$(COMPOSE) down

docker-restart: docker-down docker-up

docker-logs:
	$(COMPOSE) logs -f
