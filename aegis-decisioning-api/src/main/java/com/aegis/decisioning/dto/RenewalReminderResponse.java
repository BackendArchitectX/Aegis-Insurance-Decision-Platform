package com.aegis.decisioning.dto;

import com.aegis.decisioning.model.PolicyType;
import com.aegis.decisioning.model.RenewalStatus;
import java.time.LocalDate;

public record RenewalReminderResponse(
        String renewalId,
        String customerId,
        String policyNumber,
        String planName,
        PolicyType type,
        LocalDate dueDate,
        long totalAmount,
        int daysLeft,
        RenewalStatus status,
        String recommendedAction
) {}
