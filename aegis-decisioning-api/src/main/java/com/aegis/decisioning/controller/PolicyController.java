package com.aegis.decisioning.controller;

import com.aegis.decisioning.dto.PolicyResponse;
import com.aegis.decisioning.service.InsuranceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class PolicyController {
    private final InsuranceService insuranceService;

    public PolicyController(InsuranceService insuranceService) {
        this.insuranceService = insuranceService;
    }

    @GetMapping("/plans")
    public List<Map<String, Object>> getPlans() {
        return insuranceService.getPlans();
    }

    @GetMapping("/policies")
    public List<PolicyResponse> getPolicies() {
        return insuranceService.getPolicies();
    }

    @GetMapping("/customers/{customerId}/policies")
    public List<PolicyResponse> getPoliciesByCustomer(@PathVariable String customerId) {
        return insuranceService.getPoliciesByCustomer(customerId);
    }
}
