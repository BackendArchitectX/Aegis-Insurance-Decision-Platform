package com.aegis.decisioning.dto;

import com.aegis.decisioning.model.PolicyStatus;
import com.aegis.decisioning.model.PolicyType;
import java.time.LocalDate;

public record PolicyResponse(
        String policyNumber,
        String customerId,
        String customerName,
        String planName,
        PolicyType type,
        PolicyStatus status,
        long coverAmount,
        long premiumAmount,
        LocalDate startDate,
        LocalDate endDate
) {}
