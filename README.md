# Aegis Insurance Decisioning Platform

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-green)
![Angular](https://img.shields.io/badge/Angular-18-red)
![TypeScript](https://img.shields.io/badge/TypeScript-5.x-blue)
![Docker](https://img.shields.io/badge/Docker-Ready-blue)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

Aegis Insurance Decisioning Platform is a full-stack insurance decisioning system built for policy servicing, premium calculation, claim intake, risk evaluation, renewal workflows, and decision auditability.

The platform is designed with a clean separation between frontend and backend modules. The backend exposes REST APIs using Java and Spring Boot, while the frontend provides a role-based Angular interface for customers, agents, and admin users.

---

## Project Overview

This project simulates a real-world insurance operations platform where customers can view policies, submit claims, calculate premiums, track renewals, and where admin users can review claims using a rule-based risk decisioning engine.

The system focuses on backend design, business rule execution, clean API contracts, maintainable code structure, and production-ready engineering practices.

---

## Core Modules

- Policy Management
- Insurance Plan Discovery
- Claim Intake Workflow
- Claim Risk Triage Engine
- Premium Rating Engine
- Renewal Reminder Workflow
- Decision Audit Trail
- Admin Decision Workbench
- Customer, Agent, and Admin Role-Based UI

---

## Tech Stack

### Backend

| Technology | Usage |
|---|---|
| Java 17 | Backend application development |
| Spring Boot 3.2 | REST API and application framework |
| Spring Web | REST controller development |
| Bean Validation | Request validation |
| Spring Boot Actuator | Health check and monitoring endpoints |
| Maven | Build and dependency management |
| JUnit 5 | Unit testing |
| Spring Boot Test | Integration testing support |

### Frontend

| Technology | Usage |
|---|---|
| Angular 18 | Frontend framework |
| TypeScript | Type-safe frontend development |
| HTML5 | UI structure |
| CSS3 | Styling and responsive layout |
| Angular Routing | Page navigation |
| Angular Services | API communication |
| Standalone Components | Modular frontend design |

### DevOps and Tools

| Technology | Usage |
|---|---|
| Docker | Containerizing frontend and backend |
| Docker Compose | Running the complete application locally |
| GitHub Actions | CI pipeline |
| Git | Version control |
| Postman | API testing |
| Markdown | Project documentation |

---

## Key Features

### Policy Management

- View available insurance plans
- Fetch customer policy portfolio
- Support for health, life, term, and vehicle insurance products
- Track policy status and renewal details

### Claim Processing

- Submit new insurance claims
- Fetch claim records
- Update claim decisions
- Support admin claim review workflow

### Risk Decisioning

- Evaluate claim risk using business rules
- Generate risk score
- Assign risk band such as LOW, MEDIUM, or HIGH
- Return reason codes for every risk decision
- Support manual review for high-risk claims

### Premium Calculation

- Calculate insurance premium based on policy type
- Consider age, city tier, tenure, and smoker profile
- Return final premium with risk loading and discount details

### Renewal Workflow

- Identify policies nearing renewal
- Generate renewal reminders
- Recommend renewal actions for customers and agents

### Decision Audit

- Maintain decision traceability
- Capture trace ID, action, timestamp, and reason codes
- Help admin users review operational decisions

---

## Architecture

The project follows a layered full-stack architecture.

```text
Angular Frontend
      |
      | REST API Calls
      |
Spring Boot Backend
      |
      | Business Services
      |
In-Memory Data Store
```

Backend layer separation:

```text
Controller Layer   -> Handles REST API requests
Service Layer      -> Contains business logic
DTO Layer          -> Handles request and response objects
Model Layer        -> Represents domain entities
Exception Layer    -> Handles application errors
Config Layer       -> Contains application configuration
```

---

## Repository Structure

```text
aegis-insurance-decisioning-platform/
├── aegis-decisioning-api/
│   ├── src/main/java/
│   ├── src/main/resources/
│   ├── src/test/java/
│   └── pom.xml
│
├── aegis-decisioning-portal/
│   ├── src/app/
│   ├── src/assets/
│   ├── package.json
│   └── angular.json
│
├── docs/
│   ├── LOCAL_SETUP.md
│   ├── ARCHITECTURE.md
│   ├── API_REFERENCE.md
│   ├── DECISIONING_RULES.md
│   ├── OPERATIONS_RUNBOOK.md
│   └── ROADMAP.md
│
├── postman/
│   └── aegis-decisioning.postman_collection.json
│
├── scripts/
├── .github/workflows/
├── docker-compose.yml
├── LICENSE
└── README.md
```

---

## API Overview

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/plans` | Fetch available insurance plans |
| GET | `/api/policies` | Fetch all policies |
| GET | `/api/customers/{customerId}/policies` | Fetch policies by customer |
| GET | `/api/claims` | Fetch all claims |
| POST | `/api/claims` | Submit a new claim |
| PUT | `/api/claims/{claimNumber}/decision` | Update claim decision |
| POST | `/api/premium/calculate` | Calculate premium quote |
| POST | `/api/risk/evaluate-claim` | Evaluate claim risk |
| GET | `/api/renewals/customers/{customerId}` | Fetch renewal reminders |
| GET | `/api/decision-audit/events` | Fetch decision audit events |

---

## Sample Claim Risk Request

```json
{
  "claimNumber": "CLM-10021",
  "policyNumber": "POL-90011",
  "claimAmount": 250000,
  "claimType": "HEALTH",
  "customerTenureMonths": 8,
  "previousClaimsCount": 2
}
```

## Sample Claim Risk Response

```json
{
  "claimNumber": "CLM-10021",
  "riskScore": 72,
  "riskBand": "HIGH",
  "decision": "REVIEW_REQUIRED",
  "reasonCodes": [
    "HIGH_CLAIM_AMOUNT",
    "LOW_CUSTOMER_TENURE",
    "MULTIPLE_PRIOR_CLAIMS"
  ]
}
```

---

## Sample Premium Calculation Request

```json
{
  "policyType": "HEALTH",
  "age": 32,
  "cityTier": "TIER_1",
  "tenureYears": 2,
  "smoker": false
}
```

## Sample Premium Calculation Response

```json
{
  "policyType": "HEALTH",
  "basePremium": 12000,
  "finalPremium": 14520,
  "discountApplied": 8,
  "riskLoading": 18
}
```

---

## Demo Users

| Role | Email | Password |
|---|---|---|
| Customer | rajesh@email.com | password123 |
| Agent | agent@email.com | agent123 |
| Admin | admin@email.com | admin123 |

---

## Local Setup

### Prerequisites

Install the following tools:

- Java 17
- Maven
- Node.js
- npm
- Docker
- Docker Compose

---

## Run Backend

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

---

## Run Frontend

```bash
cd aegis-decisioning-portal
npm install
npm start
```

Frontend URL:

```text
http://localhost:4200
```

---

## Run Using Docker Compose

```bash
docker compose up --build
```

Application URLs:

| Service | URL |
|---|---|
| Frontend | http://localhost:4200 |
| Backend | http://localhost:8080 |
| Health Check | http://localhost:8080/actuator/health |

---

## Design Highlights

- Clean REST API design
- Layered backend architecture
- Modular frontend architecture
- Rule-based decisioning engine
- Traceable audit events
- Request validation at API boundary
- In-memory data store for simple local execution
- Dockerized frontend and backend
- CI-ready repository structure
- Postman collection for API testing
- Documentation for setup, architecture, APIs, rules, operations, and roadmap

---

## Current Implementation

The current version uses an in-memory data store to keep the project simple to run and review.

The backend is structured in a way that can be extended to a real database such as PostgreSQL or MySQL using Spring Data JPA without changing the public API contract.

---

## Future Enhancements

- PostgreSQL or MySQL persistence
- Spring Security with JWT authentication
- Role-based authorization
- Redis caching for premium and risk evaluation
- Kafka-based asynchronous claim event processing
- OpenAPI and Swagger UI integration
- Kubernetes deployment manifests
- Centralized logging
- Advanced fraud and anomaly detection rules
- Cloud deployment using AWS ECS or EKS

---

## Documentation

| Document | Description |
|---|---|
| `docs/LOCAL_SETUP.md` | Local setup instructions |
| `docs/ARCHITECTURE.md` | System architecture details |
| `docs/API_REFERENCE.md` | API details and examples |
| `docs/DECISIONING_RULES.md` | Claim risk and premium rule details |
| `docs/OPERATIONS_RUNBOOK.md` | Operational support guide |
| `docs/ROADMAP.md` | Future enhancement plan |

---

## Project Value

This project demonstrates practical experience in:

- Java backend development
- Spring Boot REST API design
- Angular frontend development
- Full-stack project structure
- Insurance domain workflows
- Rule-based risk decisioning
- Premium calculation logic
- Claim processing workflows
- Clean architecture
- Docker-based local deployment
- CI-ready engineering practices

---

## License

This project is licensed under the MIT License.
