package com.aegis.decisioning.dto;

import com.aegis.decisioning.model.ClaimStatus;
import com.aegis.decisioning.model.PolicyType;
import com.aegis.decisioning.model.RiskBand;
import java.time.LocalDate;

public record ClaimResponse(
        String claimNumber,
        String policyNumber,
        String customerId,
        String customerName,
        PolicyType type,
        ClaimStatus status,
        long claimAmount,
        String reason,
        LocalDate filingDate,
        int riskScore,
        RiskBand riskBand,
        String reviewNotes
) {}
