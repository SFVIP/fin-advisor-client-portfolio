package com.finadvisor.portfolio.dto;

import java.math.BigDecimal;
import java.util.List;

public record ClientDetailResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        RiskProfileResponse riskProfile,
        BigDecimal totalPortfolioValue,
        List<HoldingResponse> holdings,
        List<AdvisorNoteResponse> latestNotes
) {
}

