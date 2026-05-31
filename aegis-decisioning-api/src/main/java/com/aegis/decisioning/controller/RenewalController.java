package com.aegis.decisioning.controller;

import com.aegis.decisioning.dto.RenewalReminderResponse;
import com.aegis.decisioning.service.InsuranceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/renewals")
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class RenewalController {
    private final InsuranceService insuranceService;

    public RenewalController(InsuranceService insuranceService) {
        this.insuranceService = insuranceService;
    }

    @GetMapping("/customers/{customerId}")
    public List<RenewalReminderResponse> getRenewalsByCustomer(@PathVariable String customerId) {
        return insuranceService.getRenewalsByCustomer(customerId);
    }
}
