# Operations Runbook

## Health check

```bash
curl http://localhost:8080/actuator/health
```

Expected response contains:

```json
{"status":"UP"}
```

## Common API checks

```bash
curl http://localhost:8080/api/plans
curl http://localhost:8080/api/policies
curl http://localhost:8080/api/claims
```

## Local Docker restart

```bash
docker compose down
docker compose up --build
```

## Troubleshooting

| Issue | Check |
|---|---|
| Frontend cannot call backend | Confirm backend is running on port 8080 and CORS origin is correct |
| Backend port conflict | Set `SERVER_PORT` environment variable |
| Docker build fails | Confirm Docker Desktop is running and internet is available for dependency download |
| Angular build fails | Run `npm install` and verify Node.js version is 20+ |

## Production hardening checklist

- Add authentication and authorization
- Replace in-memory store with database persistence
- Add idempotency key handling for claim submission
- Add rate limiting for public APIs
- Add audit log persistence
- Add centralized logging and metrics dashboards
- Add Kubernetes deployment manifests
