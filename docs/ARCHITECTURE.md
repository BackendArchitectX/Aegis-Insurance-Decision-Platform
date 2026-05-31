# Architecture

Aegis Insurance Decisioning Platform is organized around policy servicing and claims decisioning workflows.

## Logical components

```text
Angular Portal
  ├─ Customer Dashboard
  ├─ Agent Dashboard
  └─ Admin Decision Workbench

Spring Boot API
  ├─ PolicyController
  ├─ ClaimController
  ├─ PremiumController
  ├─ RiskController
  ├─ RenewalController
  ├─ DecisionAuditController
  └─ InsuranceService

Decisioning Domain
  ├─ Policy portfolio
  ├─ Claim intake
  ├─ Premium rating
  ├─ Risk evaluation
  ├─ Renewal recommendation
  └─ Audit trail
```

## Request flow

1. Frontend sends a REST request to the Spring Boot API.
2. Controller validates input using DTO constraints.
3. Service applies business rules and scoring logic.
4. Response DTO is returned to the frontend.
5. Decision events are captured in the audit trail for traceability.

## Current data model

The current version uses an in-memory collection-based repository inside the service layer to keep setup lightweight. For production, replace this with repository interfaces backed by PostgreSQL or MySQL.

## Production extension points

- Add persistence using Spring Data JPA
- Add Redis for idempotency, session caching, and rate limiting
- Add Kafka for asynchronous decision events
- Add authentication using OAuth2/JWT
- Add structured logging with trace IDs
- Add Prometheus/Grafana observability
- Deploy API and portal on Kubernetes
