package com.aegis.decisioning.service;

import com.aegis.decisioning.dto.CreateClaimRequest;
import com.aegis.decisioning.dto.PremiumQuoteRequest;
import com.aegis.decisioning.dto.RiskEvaluationRequest;
import com.aegis.decisioning.model.PolicyType;
import com.aegis.decisioning.model.RiskBand;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class InsuranceServiceTest {

    private final InsuranceService insuranceService = new InsuranceService();

    @Test
    void shouldCalculatePremiumQuote() {
        PremiumQuoteRequest request = new PremiumQuoteRequest(
                PolicyType.HEALTH,
                34,
                1_000_000,
                10,
                false,
                PremiumQuoteRequest.CityTier.TIER_1
        );

        var response = insuranceService.calculatePremium(request);

        assertThat(response.finalPremium()).isGreaterThan(0);
        assertThat(response.monthlyPremium()).isGreaterThan(0);
        assertThat(response.suggestions()).isNotEmpty();
    }

    @Test
    void shouldEvaluateHighRiskClaim() {
        RiskEvaluationRequest request = new RiskEvaluationRequest(
                "AIDP-HEALTH-2024-00002",
                650_000,
                PolicyType.HEALTH,
                2,
                9,
                1
        );

        var response = insuranceService.evaluateClaimRisk(request);

        assertThat(response.riskBand()).isEqualTo(RiskBand.HIGH);
        assertThat(response.reasonCodes()).contains("HIGH_CLAIM_AMOUNT", "INSUFFICIENT_DOCUMENTS");
    }

    @Test
    void shouldCreateClaimAndAppendAuditEvent() {
        int auditCountBefore = insuranceService.getDecisionAuditEvents().size();

        CreateClaimRequest request = new CreateClaimRequest(
                "AIDP-HEALTH-2024-00002",
                "CUST001",
                "Rajesh Kumar Sharma",
                PolicyType.HEALTH,
                150_000,
                "Hospitalization expense reimbursement",
                "Hospital admission and procedure expenses",
                4
        );

        var response = insuranceService.createClaim(request);

        assertThat(response.claimNumber()).startsWith("AIDP-CLM-2025-");
        assertThat(insuranceService.getDecisionAuditEvents()).hasSize(auditCountBefore + 1);
    }
}
