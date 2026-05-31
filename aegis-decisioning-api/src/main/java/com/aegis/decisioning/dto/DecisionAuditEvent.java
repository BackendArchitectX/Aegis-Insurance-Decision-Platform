package com.aegis.decisioning.dto;

import com.aegis.decisioning.model.DecisionType;
import com.aegis.decisioning.model.RiskBand;

import java.time.LocalDateTime;
import java.util.List;

public record DecisionAuditEvent(
        String eventId,
        String traceId,
        String entityReference,
        DecisionType decisionType,
        int riskScore,
        RiskBand riskBand,
        String action,
        List<String> reasonCodes,
        LocalDateTime createdAt
) {}
