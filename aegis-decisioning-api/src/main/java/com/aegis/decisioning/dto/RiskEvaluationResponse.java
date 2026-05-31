package com.aegis.decisioning.dto;

import com.aegis.decisioning.model.RiskBand;

import java.util.List;

public record RiskEvaluationResponse(
        String policyNumber,
        int riskScore,
        RiskBand riskBand,
        String recommendation,
        List<String> reasonCodes
) {}
