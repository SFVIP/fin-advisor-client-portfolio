package com.finadvisor.portfolio.dto;

import com.finadvisor.portfolio.entity.RiskLevel;
import java.math.BigDecimal;
import java.util.Map;

public record DashboardResponse(
        long totalClients,
        BigDecimal totalPortfolioValue,
        Map<RiskLevel, Long> riskProfileSummary
) {
}

