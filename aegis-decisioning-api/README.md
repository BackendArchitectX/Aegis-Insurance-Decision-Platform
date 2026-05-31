# Aegis Decisioning API

Java Spring Boot REST API for policy servicing, premium rating, claim risk evaluation, renewal reminders, and decision audit events.

## Requirements

- Java 17+
- Maven 3.9+

## Run locally

```bash
mvn spring-boot:run
```

## Test

```bash
mvn test
```

## Useful endpoints

```text
GET  /actuator/health
GET  /swagger-ui.html
GET  /api/plans
GET  /api/policies
GET  /api/claims
POST /api/claims
POST /api/premium/calculate
POST /api/risk/evaluate-claim
GET  /api/decision-audit/events
```

## Configuration

| Environment variable | Default | Purpose |
|---|---|---|
| `SERVER_PORT` | `8080` | Backend HTTP port |
| `APP_CORS_ALLOWED_ORIGIN` | `http://localhost:4200` | Allowed frontend origin |
