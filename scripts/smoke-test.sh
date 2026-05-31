#!/usr/bin/env bash
set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080}"

echo "Checking backend health"
curl -fsS "$BASE_URL/actuator/health" | grep -q "UP"

echo "Checking plans API"
curl -fsS "$BASE_URL/api/plans" > /dev/null

echo "Checking premium API"
curl -fsS -X POST "$BASE_URL/api/premium/calculate"   -H "Content-Type: application/json"   -d '{"policyType":"HEALTH","age":34,"coverAmount":1000000,"tenure":10,"smoker":false,"cityTier":"TIER_1"}' > /dev/null

echo "Smoke test completed"
