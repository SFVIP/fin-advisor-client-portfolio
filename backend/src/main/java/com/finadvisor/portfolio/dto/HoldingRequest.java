package com.finadvisor.portfolio.dto;

import com.finadvisor.portfolio.entity.ProductType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record HoldingRequest(
        @NotBlank @Size(max = 160) String productName,
        @NotNull ProductType productType,
        @NotNull @DecimalMin("0.01") BigDecimal marketValue,
        @NotNull @DecimalMin("0.00") @DecimalMax("100.00") BigDecimal allocationPercentage
) {
}

