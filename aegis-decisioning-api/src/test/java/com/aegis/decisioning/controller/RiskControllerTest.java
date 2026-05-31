package com.aegis.decisioning.controller;

import com.aegis.decisioning.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RiskController.class)
class RiskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private InsuranceService insuranceService;

    @Test
    void shouldRejectInvalidRiskRequest() throws Exception {
        String payload = """
                {
                  "policyNumber": "",
                  "claimAmount": 0,
                  "policyType": "HEALTH",
                  "documentCount": 0,
                  "hospitalizationDays": 0,
                  "previousClaims": 0
                }
                """;

        mockMvc.perform(post("/api/risk/evaluate-claim")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isBadRequest());
    }
}
