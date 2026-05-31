package com.aegis.decisioning.dto;

import com.aegis.decisioning.model.PolicyType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RiskEvaluationRequest(
        @NotBlank String policyNumber,
        @Min(1) double claimAmount,
        @NotNull PolicyType policyType,
        @Min(0) int documentCount,
        @Min(0) int hospitalizationDays,
        @Min(0) int previousClaims
) {}
