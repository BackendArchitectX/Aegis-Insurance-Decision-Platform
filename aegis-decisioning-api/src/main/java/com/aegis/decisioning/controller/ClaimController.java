package com.aegis.decisioning.controller;

import com.aegis.decisioning.dto.ClaimDecisionRequest;
import com.aegis.decisioning.dto.ClaimResponse;
import com.aegis.decisioning.dto.CreateClaimRequest;
import com.aegis.decisioning.service.InsuranceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/claims")
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class ClaimController {
    private final InsuranceService insuranceService;

    public ClaimController(InsuranceService insuranceService) {
        this.insuranceService = insuranceService;
    }

    @GetMapping
    public List<ClaimResponse> getClaims() {
        return insuranceService.getClaims();
    }

    @PostMapping
    public ClaimResponse createClaim(@Valid @RequestBody CreateClaimRequest request) {
        return insuranceService.createClaim(request);
    }

    @PutMapping("/{claimNumber}/decision")
    public ClaimResponse updateClaimDecision(@PathVariable String claimNumber, @Valid @RequestBody ClaimDecisionRequest request) {
        return insuranceService.updateClaimDecision(claimNumber, request);
    }
}
