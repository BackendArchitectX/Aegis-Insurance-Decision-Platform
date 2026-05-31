package com.aegis.decisioning.dto;

import com.aegis.decisioning.model.ClaimStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClaimDecisionRequest(
        @NotNull ClaimStatus status,
        @NotBlank String reviewNotes,
        Long approvedAmount
) {}
