# Aegis Insurance Decisioning Platform

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-green)
![Angular](https://img.shields.io/badge/Angular-18-red)
![TypeScript](https://img.shields.io/badge/TypeScript-5.x-blue)
![Docker](https://img.shields.io/badge/Docker-Ready-blue)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

Aegis Insurance Decisioning Platform is a full-stack insurance decisioning and operations platform designed for policy servicing, premium calculation, claim intake, claim risk triage, renewal workflows, and decision auditability.

The project follows a professional full-stack architecture with a Java Spring Boot backend and Angular frontend. It is structured with clean REST APIs, modular business services, local Docker support, CI-ready configuration, Postman collection, and detailed engineering documentation.

---

## Key Features

- Policy and insurance plan discovery
- Customer policy portfolio management
- Claim submission and decision workflow
- Rule-based claim risk evaluation
- Premium quote calculation
- Renewal reminder workflow
- Decision audit trail with trace IDs
- Admin decision workbench
- Role-based user experience for customer, agent, and admin users
- Health check and observability support using Spring Boot Actuator
- Docker-based local full-stack execution

---

## Tech Stack

### Frontend

| Technology | Purpose |
|---|---|
| Angular 18 | Frontend application framework |
| TypeScript | Type-safe frontend development |
| HTML5 | Page structure |
| CSS3 | Styling and responsive UI |
| Angular Standalone Components | Component-based UI development |
| Angular Routing | Client-side navigation |
| Angular Services | API communication and business logic separation |

### Backend

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming language |
| Spring Boot 3.2 | Backend application framework |
| Spring Web | REST API development |
| Bean Validation | Request validation at API boundary |
| Spring Boot Actuator | Health check and basic observability |
| Maven | Dependency management and build automation |
| JUnit 5 | Unit and integration testing |
| Spring Boot Test | Backend test support |

### DevOps and Tooling

| Technology | Purpose |
|---|---|
| Docker | Containerization |
| Docker Compose | Local full-stack runtime |
| GitHub Actions | CI workflow |
| Git | Version control |
| Postman | API testing and documentation |
| Markdown | Technical documentation |

---

## Platform Capabilities

### Policy Management

The platform provides policy and plan discovery for multiple insurance products such as life, health, term, and vehicle insurance. Customers can view available plans and policy details through the frontend.

### Claim Processing

Customers can submit claims, and admin users can review claim records. The backend supports claim intake, claim status tracking, and reviewer decision updates.

### Risk Decisioning

The claim risk triage module evaluates submitted claims using deterministic business rules. It generates risk bands, risk scores, and reason codes to support faster reviewer decisions.

### Premium Rating

The premium calculation module generates policy quotes based on policy type, customer age, city tier, tenure, and smoker profile.

### Renewal Workflow

The renewal reminder workflow identifies policies nearing expiry and recommends renewal actions for customers, agents, and administrators.

### Decision Audit Trail

Every important operational decision can be traced using audit events containing trace IDs, action types, timestamps, and reason codes.

---

## Repository Structure

```text
aegis-insurance-decisioning-platform/
├── aegis-decisioning-api/         # Java Spring Boot REST API
├── aegis-decisioning-portal/      # Angular frontend application
├── docs/                          # Architecture, API, setup, and runbook docs
├── postman/                       # Postman API collection
├── scripts/                       # Local helper scripts
├── .github/workflows/             # GitHub Actions CI workflow
├── docker-compose.yml             # Local full-stack Docker runtime
├── LICENSE
└── README.md
Architecture Overview

The platform follows a clean layered architecture.

Frontend - Angular
        |
        | REST API calls
        |
Backend - Spring Boot
        |
        | Business services
        |
In-memory data store

Backend package structure:

controller  -> REST API endpoints
service     -> Business logic
model       -> Domain objects
dto         -> Request and response payloads
exception   -> Global exception handling
config      -> Application configuration

This separation keeps the codebase maintainable, testable, and ready for future database integration.

Quick Start
Prerequisites

Install the following tools:

Java 17
Maven
Node.js
npm
Docker
Docker Compose
Run Backend Locally
cd aegis-decisioning-api
mvn spring-boot:run

Backend will start at:

http://localhost:8080

Health check:

curl http://localhost:8080/actuator/health
Run Frontend Locally
cd aegis-decisioning-portal
npm install
npm start

Frontend will start at:

http://localhost:4200
Run Full Application Using Docker Compose
docker compose up --build

Available services:

Service	URL
Frontend	http://localhost:4200
Backend
http://localhost:8080
Actuator Health
http://localhost:8080/actuator/health
Demo Users
Role	Email	Password
Customer	rajesh@email.com
password123
Agent	agent@email.com
agent123
Admin	admin@email.com
admin123
API Overview
Method	Endpoint	Description
GET	/api/plans	Fetch available insurance plans
GET	/api/policies	Fetch all policies
GET	/api/customers/{customerId}/policies	Fetch policies for a customer
GET	/api/claims	Fetch submitted claims
POST	/api/claims	Submit a new claim
PUT	/api/claims/{claimNumber}/decision	Update claim decision
POST	/api/premium/calculate	Calculate premium quote
POST	/api/risk/evaluate-claim	Evaluate claim risk
GET	/api/renewals/customers/{customerId}	Fetch renewal reminders
GET	/api/decision-audit/events	Fetch decision audit events

Detailed API examples are available in:

docs/API_REFERENCE.md
postman/aegis-decisioning.postman_collection.json
Sample Premium Calculation Request
{
  "policyType": "HEALTH",
  "age": 32,
  "cityTier": "TIER_1",
  "tenureYears": 2,
  "smoker": false
}

Sample response:

{
  "policyType": "HEALTH",
  "basePremium": 12000,
  "finalPremium": 14520,
  "discountApplied": 8,
  "riskLoading": 18
}
Sample Claim Risk Evaluation Request
{
  "claimNumber": "CLM-10021",
  "policyNumber": "POL-90011",
  "claimAmount": 250000,
  "claimType": "HEALTH",
  "customerTenureMonths": 8,
  "previousClaimsCount": 2
}

Sample response:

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
Design Highlights
Full-stack Angular and Spring Boot architecture
RESTful API design
Controller, service, DTO, model, and exception layer separation
Request validation using Bean Validation
Deterministic business rule processing
In-memory data store for simple local setup
Modular design for policy, claim, premium, renewal, risk, and audit workflows
Traceable decision audit events
Environment-driven CORS configuration
Actuator-based health checks
Dockerized frontend and backend runtime
CI-ready GitHub Actions workflow
Current Implementation Note

This project currently uses an in-memory data store to keep the setup lightweight and easy to review.

The backend is intentionally designed so the persistence layer can be migrated to PostgreSQL or MySQL using Spring Data JPA without changing the public API contract.

Future Enhancements
PostgreSQL or MySQL persistence
Spring Security with JWT authentication
Role-based authorization
Kafka-based asynchronous claim event processing
Redis caching for premium and risk evaluation responses
OpenAPI Swagger UI integration
Centralized logging with ELK stack
Cloud deployment on AWS ECS or EKS
Kubernetes deployment manifests
Advanced fraud and claim anomaly detection rules
Documentation
Document	Purpose
docs/LOCAL_SETUP.md	Local setup instructions
docs/ARCHITECTURE.md	System architecture and design notes
docs/API_REFERENCE.md	API details and request examples
docs/DECISIONING_RULES.md	Claim risk and decisioning rules
docs/OPERATIONS_RUNBOOK.md	Operational support notes
docs/ROADMAP.md	Future enhancement roadmap
Project Use Case

This project is suitable for demonstrating:

Java backend engineering skills
Spring Boot REST API development
Angular frontend development
Full-stack project structuring
Insurance domain understanding
Rule-based decisioning workflows
Clean architecture and modular design
Docker-based local deployment
SDE-2/SDE-3 level backend project explanation
License

This project is licensed under the MIT License. See LICENSE for details.
