package com.aegis.decisioning.service;

import com.aegis.decisioning.dto.*;
import com.aegis.decisioning.model.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class InsuranceService {
    private final List<PolicyResponse> policies = new CopyOnWriteArrayList<>();
    private final List<ClaimResponse> claims = new CopyOnWriteArrayList<>();
    private final List<RenewalReminderResponse> renewals = new CopyOnWriteArrayList<>();
    private final List<DecisionAuditEvent> decisionAuditEvents = new CopyOnWriteArrayList<>();

    public InsuranceService() {
        policies.add(new PolicyResponse("AIDP-LIFE-2024-00001", "CUST001", "Rajesh Kumar Sharma", "Aegis Life Secure", PolicyType.LIFE, PolicyStatus.ACTIVE, 5_000_000, 25_000, LocalDate.of(2024, 3, 1), LocalDate.of(2044, 3, 1)));
        policies.add(new PolicyResponse("AIDP-HEALTH-2024-00002", "CUST001", "Rajesh Kumar Sharma", "Aegis Health Matrix", PolicyType.HEALTH, PolicyStatus.ACTIVE, 1_000_000, 12_000, LocalDate.of(2024, 6, 15), LocalDate.of(2025, 6, 15)));
        policies.add(new PolicyResponse("AIDP-VEH-2024-00004", "CUST001", "Rajesh Kumar Sharma", "Aegis Motor Risk Cover", PolicyType.VEHICLE, PolicyStatus.ACTIVE, 800_000, 15_000, LocalDate.of(2024, 8, 1), LocalDate.of(2025, 8, 1)));

        claims.add(new ClaimResponse("AIDP-CLM-2025-00001", "AIDP-HEALTH-2024-00002", "CUST001", "Rajesh Kumar Sharma", PolicyType.HEALTH, ClaimStatus.SUBMITTED, 150_000, "Hospitalization - Knee Surgery", LocalDate.of(2025, 2, 20), 42, RiskBand.MEDIUM, null));
        claims.add(new ClaimResponse("AIDP-CLM-2025-00002", "AIDP-VEH-2024-00004", "CUST001", "Rajesh Kumar Sharma", PolicyType.VEHICLE, ClaimStatus.UNDER_REVIEW, 45_000, "Vehicle Accident - Front Bumper Damage", LocalDate.of(2025, 1, 12), 28, RiskBand.LOW, "Assigned to surveyor for inspection"));

        renewals.add(new RenewalReminderResponse("REN001", "CUST001", "AIDP-LIFE-2024-00001", "Aegis Life Secure", PolicyType.LIFE, LocalDate.of(2025, 3, 1), 29_500, -12, RenewalStatus.OVERDUE, "Pay immediately to avoid policy lapse."));
        renewals.add(new RenewalReminderResponse("REN002", "CUST001", "AIDP-HEALTH-2024-00002", "Aegis Health Matrix", PolicyType.HEALTH, LocalDate.of(2025, 6, 15), 14_160, 28, RenewalStatus.DUE_SOON, "Renew before due date to keep hospitalization coverage active."));
        renewals.add(new RenewalReminderResponse("REN003", "CUST001", "AIDP-VEH-2024-00004", "Aegis Motor Risk Cover", PolicyType.VEHICLE, LocalDate.of(2025, 8, 1), 17_700, 75, RenewalStatus.UPCOMING, "Review IDV and add-ons before renewal."));

        decisionAuditEvents.add(new DecisionAuditEvent("EVT-0001", "TRC-AIDP-0001", "AIDP-CLM-2025-00001", DecisionType.CLAIM_TRIAGE, 42, RiskBand.MEDIUM, "MANUAL_REVIEW", List.of("MEDICAL_CLAIM", "DOCUMENT_VERIFICATION_REQUIRED"), LocalDateTime.now().minusDays(3)));
        decisionAuditEvents.add(new DecisionAuditEvent("EVT-0002", "TRC-AIDP-0002", "AIDP-VEH-2024-00004", DecisionType.RENEWAL_RETENTION, 28, RiskBand.LOW, "AUTO_RENEWAL_REMINDER", List.of("LOW_RISK_CUSTOMER", "ACTIVE_POLICY"), LocalDateTime.now().minusDays(1)));
    }

    public List<Map<String, Object>> getPlans() {
        return List.of(
                Map.of("id", "PLAN-LIFE-001", "name", "Aegis Life Secure", "type", PolicyType.LIFE, "minPremium", 5000, "minCover", 500000),
                Map.of("id", "PLAN-HEALTH-001", "name", "Aegis Health Matrix", "type", PolicyType.HEALTH, "minPremium", 4000, "minCover", 300000),
                Map.of("id", "PLAN-TERM-001", "name", "Aegis Term Matrix", "type", PolicyType.TERM, "minPremium", 5880, "minCover", 2500000),
                Map.of("id", "PLAN-VEH-001", "name", "Aegis Motor Risk Cover", "type", PolicyType.VEHICLE, "minPremium", 3000, "minCover", 200000)
        );
    }

    public List<PolicyResponse> getPolicies() {
        return policies.stream().sorted(Comparator.comparing(PolicyResponse::policyNumber)).toList();
    }

    public List<PolicyResponse> getPoliciesByCustomer(String customerId) {
        return policies.stream().filter(p -> p.customerId().equalsIgnoreCase(customerId)).toList();
    }

    public List<ClaimResponse> getClaims() {
        return claims.stream().sorted(Comparator.comparing(ClaimResponse::filingDate).reversed()).toList();
    }

    public ClaimResponse createClaim(CreateClaimRequest request) {
        int riskScore = calculateClaimRiskScore(request.claimAmount(), request.documentCount(), request.type());
        RiskBand riskBand = resolveRiskBand(riskScore);
        String claimNumber = "AIDP-CLM-2025-" + String.format("%05d", claims.size() + 1);
        ClaimResponse response = new ClaimResponse(
                claimNumber,
                request.policyNumber(),
                request.customerId(),
                request.customerName(),
                request.type(),
                ClaimStatus.SUBMITTED,
                request.claimAmount(),
                request.reason(),
                LocalDate.now(),
                riskScore,
                riskBand,
                null
        );
        claims.add(response);
        decisionAuditEvents.add(new DecisionAuditEvent(
                "EVT-" + String.format("%04d", decisionAuditEvents.size() + 1),
                "TRC-" + claimNumber,
                claimNumber,
                DecisionType.CLAIM_TRIAGE,
                riskScore,
                riskBand,
                riskBand == RiskBand.HIGH ? "SENIOR_REVIEW" : riskBand == RiskBand.MEDIUM ? "MANUAL_REVIEW" : "STRAIGHT_THROUGH_PROCESSING",
                List.of("CLAIM_SUBMITTED", "RISK_SCORE_CALCULATED"),
                LocalDateTime.now()
        ));
        return response;
    }

    public ClaimResponse updateClaimDecision(String claimNumber, ClaimDecisionRequest request) {
        ClaimResponse existing = claims.stream()
                .filter(c -> c.claimNumber().equalsIgnoreCase(claimNumber))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Claim not found: " + claimNumber));

        ClaimResponse updated = new ClaimResponse(
                existing.claimNumber(), existing.policyNumber(), existing.customerId(), existing.customerName(),
                existing.type(), request.status(), existing.claimAmount(), existing.reason(), existing.filingDate(),
                existing.riskScore(), existing.riskBand(), request.reviewNotes()
        );
        claims.remove(existing);
        claims.add(updated);
        decisionAuditEvents.add(new DecisionAuditEvent(
                "EVT-" + String.format("%04d", decisionAuditEvents.size() + 1),
                "TRC-" + claimNumber + "-DECISION",
                claimNumber,
                DecisionType.CLAIM_TRIAGE,
                existing.riskScore(),
                existing.riskBand(),
                request.status().name(),
                List.of("CLAIM_DECISION_UPDATED", "REVIEWER_ACTION_CAPTURED"),
                LocalDateTime.now()
        ));
        return updated;
    }

    public PremiumQuoteResponse calculatePremium(PremiumQuoteRequest request) {
        Map<PolicyType, Double> multiplier = Map.of(
                PolicyType.LIFE, 0.012,
                PolicyType.HEALTH, 0.018,
                PolicyType.TERM, 0.006,
                PolicyType.VEHICLE, 0.028
        );
        double cityMultiplier = switch (request.cityTier()) {
            case TIER_1 -> 1.12;
            case TIER_2 -> 1.05;
            case TIER_3 -> 1.00;
        };
        double ageLoading = request.age() > 50 ? 0.35 : request.age() > 40 ? 0.22 : request.age() > 30 ? 0.12 : 0.05;
        double smokerLoading = request.smoker() ? 0.25 : 0.0;
        double tenureDiscount = request.tenure() >= 20 ? 0.10 : request.tenure() >= 10 ? 0.06 : 0.0;
        long basePremium = Math.round(request.coverAmount() * multiplier.get(request.policyType()) * cityMultiplier);
        long riskLoading = Math.round(basePremium * (ageLoading + smokerLoading - tenureDiscount));
        long premiumBeforeTax = Math.max(basePremium + riskLoading, 800);
        long gstAmount = Math.round(premiumBeforeTax * 0.18);
        long finalPremium = premiumBeforeTax + gstAmount;
        RiskBand riskBand = ageLoading + smokerLoading > 0.45 ? RiskBand.HIGH : ageLoading + smokerLoading > 0.20 ? RiskBand.MEDIUM : RiskBand.LOW;

        List<String> suggestions = new ArrayList<>();
        suggestions.add("Choose yearly payment mode to reduce renewal follow-ups.");
        suggestions.add(request.smoker() ? "Smoker loading applied; underwriting verification required." : "Non-smoker profile keeps premium loading lower.");
        suggestions.add(request.tenure() < 10 ? "Longer tenure can improve protection continuity." : "Selected tenure is suitable for long-term protection.");

        return new PremiumQuoteResponse(request.policyType(), basePremium, riskLoading, gstAmount, finalPremium, Math.round(finalPremium / 12.0), riskBand, suggestions);
    }

    public List<RenewalReminderResponse> getRenewalsByCustomer(String customerId) {
        return renewals.stream().filter(r -> r.customerId().equalsIgnoreCase(customerId)).toList();
    }

    public List<DecisionAuditEvent> getDecisionAuditEvents() {
        return decisionAuditEvents.stream()
                .sorted(Comparator.comparing(DecisionAuditEvent::createdAt).reversed())
                .toList();
    }

    private int calculateClaimRiskScore(long claimAmount, int documentCount, PolicyType type) {
        int amountScore = (int) Math.min(55, claimAmount / 10_000);
        int documentScore = documentCount < 2 ? 25 : documentCount > 4 ? -5 : 5;
        int typeScore = type == PolicyType.HEALTH ? 12 : type == PolicyType.VEHICLE ? 8 : 15;
        return Math.max(1, Math.min(100, amountScore + documentScore + typeScore));
    }

    private RiskBand resolveRiskBand(int riskScore) {
        if (riskScore >= 65) return RiskBand.HIGH;
        if (riskScore >= 35) return RiskBand.MEDIUM;
        return RiskBand.LOW;
    }

    public RiskEvaluationResponse evaluateClaimRisk(RiskEvaluationRequest request) {
        int score = 20;
        java.util.List<String> reasonCodes = new java.util.ArrayList<>();

        if (request.claimAmount() > 500_000) {
            score += 25;
            reasonCodes.add("HIGH_CLAIM_AMOUNT");
        }
        if (request.documentCount() < 3) {
            score += 20;
            reasonCodes.add("INSUFFICIENT_DOCUMENTS");
        }
        if (request.hospitalizationDays() > 7) {
            score += 15;
            reasonCodes.add("EXTENDED_HOSPITALIZATION");
        }
        if (request.previousClaims() > 0) {
            score += request.previousClaims() * 10;
            reasonCodes.add("PREVIOUS_CLAIM_HISTORY");
        }
        if (request.policyType() == PolicyType.VEHICLE && request.claimAmount() > 300_000) {
            score += 10;
            reasonCodes.add("VEHICLE_HIGH_VALUE_REPAIR");
        }

        int finalScore = Math.min(score, 100);
        RiskBand riskBand = finalScore >= 75 ? RiskBand.HIGH : finalScore >= 45 ? RiskBand.MEDIUM : RiskBand.LOW;
        String recommendation = switch (riskBand) {
            case HIGH -> "Route to senior claim reviewer with fraud verification.";
            case MEDIUM -> "Route to manual review with document validation.";
            case LOW -> "Eligible for straight-through claim processing.";
        };

        return new RiskEvaluationResponse(request.policyNumber(), finalScore, riskBand, recommendation, reasonCodes);
    }

}
