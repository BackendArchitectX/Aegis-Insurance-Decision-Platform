# API Reference

Base URL:

```text
http://localhost:8080
```

## Plans

### Fetch plans

```http
GET /api/plans
```

## Policies

### Fetch all policies

```http
GET /api/policies
```

### Fetch policies by customer

```http
GET /api/customers/{customerId}/policies
```

Example:

```bash
curl http://localhost:8080/api/customers/CUST001/policies
```

## Claims

### Fetch claims

```http
GET /api/claims
```

### Create claim

```http
POST /api/claims
Content-Type: application/json
```

```json
{
  "policyNumber": "AIDP-HEALTH-2024-00002",
  "customerId": "CUST001",
  "customerName": "Rajesh Kumar Sharma",
  "type": "HEALTH",
  "claimAmount": 150000,
  "reason": "Hospitalization expense reimbursement",
  "description": "Hospital admission and procedure expenses",
  "documentCount": 4
}
```

### Update claim decision

```http
PUT /api/claims/{claimNumber}/decision
Content-Type: application/json
```

```json
{
  "status": "APPROVED",
  "reviewNotes": "Documents verified and claim approved",
  "approvedAmount": 125000
}
```

## Premium

### Calculate premium

```http
POST /api/premium/calculate
Content-Type: application/json
```

```json
{
  "policyType": "HEALTH",
  "age": 34,
  "coverAmount": 1000000,
  "tenure": 10,
  "smoker": false,
  "cityTier": "TIER_1"
}
```

## Risk

### Evaluate claim risk

```http
POST /api/risk/evaluate-claim
Content-Type: application/json
```

```json
{
  "policyNumber": "AIDP-HEALTH-2024-00002",
  "claimAmount": 650000,
  "policyType": "HEALTH",
  "documentCount": 2,
  "hospitalizationDays": 9,
  "previousClaims": 1
}
```

## Renewals

### Fetch customer renewals

```http
GET /api/renewals/customers/{customerId}
```

## Decision audit

### Fetch decision events

```http
GET /api/decision-audit/events
```
