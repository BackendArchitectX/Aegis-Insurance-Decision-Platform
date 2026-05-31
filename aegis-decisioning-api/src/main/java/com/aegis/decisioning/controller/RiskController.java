package com.aegis.decisioning.controller;

import com.aegis.decisioning.dto.RiskEvaluationRequest;
import com.aegis.decisioning.dto.RiskEvaluationResponse;
import com.aegis.decisioning.service.InsuranceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/risk")
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class RiskController {

    private final InsuranceService insuranceService;

    public RiskController(InsuranceService insuranceService) {
        this.insuranceService = insuranceService;
    }

    @PostMapping("/evaluate-claim")
    public RiskEvaluationResponse evaluateClaimRisk(@Valid @RequestBody RiskEvaluationRequest request) {
        return insuranceService.evaluateClaimRisk(request);
    }
}
