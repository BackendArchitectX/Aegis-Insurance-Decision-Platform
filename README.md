# Aegis Insurance Decisioning Platform

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-green)
![Angular](https://img.shields.io/badge/Angular-18-red)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

Aegis Insurance Decisioning Platform is a full-stack insurance operations system for policy servicing, premium rating, claim intake, claim risk triage, renewal workflows, and decision auditability.

The repository is structured as a professional engineering project with separate frontend and backend modules, documented APIs, local Docker support, CI workflow, sample requests, and system design notes.

## Platform capabilities

- Policy and plan discovery for life, health, term, and vehicle insurance products
- Claim submission and reviewer decision workflow
- Rule-based claim risk scoring with reason codes and risk bands
- Premium quote calculation using policy type, age, city tier, tenure, and smoker profile
- Renewal reminder workflow with recommended actions
- Decision audit trail with trace IDs, actions, timestamps, and reason codes
- Role-based frontend experience for customer, agent, and admin users
- Admin decision workbench for claim and risk operations

## Tech stack

| Layer | Technology |
|---|---|
| Frontend | Angular 18, TypeScript, Standalone Components, CSS |
| Backend | Java 17, Spring Boot 3, Spring Web, Bean Validation, Actuator |
| Testing | JUnit 5, Spring Boot Test |
| DevOps | Docker, Docker Compose, GitHub Actions |
| Documentation | Markdown docs, Postman collection |

## Repository structure

```text
aegis-insurance-decisioning-platform/
├── aegis-decisioning-api/         # Java Spring Boot REST API
├── aegis-decisioning-portal/      # Angular web application
├── docs/                          # Architecture, APIs, setup, operations
├── postman/                       # API request collection
├── scripts/                       # Local helper scripts
├── .github/workflows/             # CI pipeline
├── docker-compose.yml             # Local full-stack runtime
└── README.md
```

## Quick start

### Backend

```bash
cd aegis-decisioning-api
mvn spring-boot:run
```

Backend URL:

```text
http://localhost:8080
```

Health check:

```bash
curl http://localhost:8080/actuator/health
```

### Frontend

```bash
cd aegis-decisioning-portal
npm install
npm start
```

Frontend URL:

```text
http://localhost:4200
```

### Docker Compose

```bash
docker compose up --build
```

Services:

| Service | URL |
|---|---|
| Frontend | http://localhost:4200 |
| Backend | http://localhost:8080 |
| Actuator Health | http://localhost:8080/actuator/health |

## Demo users

| Role | Email | Password |
|---|---|---|
| Customer | rajesh@email.com | password123 |
| Agent | agent@email.com | agent123 |
| Admin | admin@email.com | admin123 |

## API overview

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/plans` | Fetch available insurance plans |
| GET | `/api/policies` | Fetch policy portfolio |
| GET | `/api/customers/{customerId}/policies` | Fetch customer policies |
| GET | `/api/claims` | Fetch submitted claims |
| POST | `/api/claims` | File a new claim |
| PUT | `/api/claims/{claimNumber}/decision` | Update claim decision |
| POST | `/api/premium/calculate` | Generate premium quote |
| POST | `/api/risk/evaluate-claim` | Evaluate claim risk |
| GET | `/api/renewals/customers/{customerId}` | Fetch renewal reminders |
| GET | `/api/decision-audit/events` | Fetch decision audit events |

Detailed API examples are available in [`docs/API_REFERENCE.md`](docs/API_REFERENCE.md) and [`postman/aegis-decisioning.postman_collection.json`](postman/aegis-decisioning.postman_collection.json).

## Design highlights

- Controller, service, DTO, model, and exception-handler separation
- Validation at REST boundary using Bean Validation
- Deterministic rule-based scoring for claim risk evaluation
- Traceable decision audit events for operational review
- Environment-driven CORS configuration
- Actuator endpoints for health and basic observability
- Dockerized frontend and backend runtime

## Current implementation note

This repository uses an in-memory data store to keep local setup simple and reviewable. The backend is intentionally structured so persistence can be moved to PostgreSQL/MySQL with JPA repositories without changing the public API contract.

## Documentation

- [`docs/LOCAL_SETUP.md`](docs/LOCAL_SETUP.md)
- [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md)
- [`docs/API_REFERENCE.md`](docs/API_REFERENCE.md)
- [`docs/DECISIONING_RULES.md`](docs/DECISIONING_RULES.md)
- [`docs/OPERATIONS_RUNBOOK.md`](docs/OPERATIONS_RUNBOOK.md)
- [`docs/ROADMAP.md`](docs/ROADMAP.md)

## License

This project is licensed under the MIT License. See [`LICENSE`](LICENSE) for details.
