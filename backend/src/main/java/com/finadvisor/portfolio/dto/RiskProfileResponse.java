package com.finadvisor.portfolio.dto;

import com.finadvisor.portfolio.entity.RiskLevel;

public record RiskProfileResponse(
        RiskLevel riskLevel,
        String investmentGoal,
        int timeHorizonYears
) {
}

