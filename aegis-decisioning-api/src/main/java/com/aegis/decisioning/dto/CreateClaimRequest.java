package com.aegis.decisioning.dto;

import com.aegis.decisioning.model.PolicyType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateClaimRequest(
        @NotBlank String policyNumber,
        @NotBlank String customerId,
        @NotBlank String customerName,
        @NotNull PolicyType type,
        @Min(1000) long claimAmount,
        @NotBlank String reason,
        String description,
        int documentCount
) {}
