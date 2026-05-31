package com.aegis.decisioning.controller;

import com.aegis.decisioning.dto.DecisionAuditEvent;
import com.aegis.decisioning.service.InsuranceService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/decision-audit")
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class DecisionAuditController {
    private final InsuranceService insuranceService;

    public DecisionAuditController(InsuranceService insuranceService) {
        this.insuranceService = insuranceService;
    }

    @GetMapping("/events")
    public List<DecisionAuditEvent> getDecisionAuditEvents() {
        return insuranceService.getDecisionAuditEvents();
    }
}
