# Local Setup

## Prerequisites

- Java 17+
- Maven 3.9+
- Node.js 20+
- npm 10+
- Docker Desktop, optional

## Backend

```bash
cd aegis-decisioning-api
mvn spring-boot:run
```

Verify:

```bash
curl http://localhost:8080/actuator/health
```

## Frontend

```bash
cd aegis-decisioning-portal
npm install
npm start
```

Open `http://localhost:4200`.

## Docker

From the repository root:

```bash
docker compose up --build
```

## Smoke test

```bash
./scripts/smoke-test.sh
```
