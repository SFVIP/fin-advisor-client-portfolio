package com.finadvisor.portfolio.dto;

import java.math.BigDecimal;

import com.finadvisor.portfolio.entity.RiskLevel;

public record ClientSummaryResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        RiskLevel riskLevel,
        BigDecimal totalPortfolioValue
) {
}

