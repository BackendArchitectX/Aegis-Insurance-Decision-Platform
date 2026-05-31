package com.aegis.decisioning.controller;

import com.aegis.decisioning.dto.PremiumQuoteRequest;
import com.aegis.decisioning.dto.PremiumQuoteResponse;
import com.aegis.decisioning.service.InsuranceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/premium")
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class PremiumController {
    private final InsuranceService insuranceService;

    public PremiumController(InsuranceService insuranceService) {
        this.insuranceService = insuranceService;
    }

    @PostMapping("/calculate")
    public PremiumQuoteResponse calculate(@Valid @RequestBody PremiumQuoteRequest request) {
        return insuranceService.calculatePremium(request);
    }
}
