package com.finadvisor.portfolio.dto;

import com.finadvisor.portfolio.entity.RiskLevel;
import java.math.BigDecimal;

public record ClientSummaryResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        RiskLevel riskLevel,
        BigDecimal totalPortfolioValue
) {
}

