package com.aegis.decisioning.dto;

import com.aegis.decisioning.model.PolicyType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record PremiumQuoteRequest(
        @NotNull PolicyType policyType,
        @Min(18) @Max(75) int age,
        @Min(100000) long coverAmount,
        @Min(1) @Max(30) int tenure,
        boolean smoker,
        @NotNull CityTier cityTier
) {
    public enum CityTier { TIER_1, TIER_2, TIER_3 }
}
