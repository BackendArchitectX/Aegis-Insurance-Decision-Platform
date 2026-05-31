package com.aegis.decisioning.dto;

import com.aegis.decisioning.model.PolicyType;
import com.aegis.decisioning.model.RiskBand;
import java.util.List;

public record PremiumQuoteResponse(
        PolicyType policyType,
        long basePremium,
        long riskLoading,
        long gstAmount,
        long finalPremium,
        long monthlyPremium,
        RiskBand riskBand,
        List<String> suggestions
) {}
