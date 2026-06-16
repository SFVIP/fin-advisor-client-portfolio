package com.finadvisor.portfolio.dto;

import com.finadvisor.portfolio.entity.RiskLevel;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RiskProfileRequest(
        @NotNull RiskLevel riskLevel,
        @NotBlank @Size(max = 255) String investmentGoal,
        @Min(1) @Max(60) int timeHorizonYears
) {
}

