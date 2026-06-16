package com.finadvisor.portfolio.dto;

import com.finadvisor.portfolio.entity.ProductType;
import java.math.BigDecimal;

public record HoldingResponse(
        Long id,
        String productName,
        ProductType productType,
        BigDecimal marketValue,
        BigDecimal allocationPercentage
) {
}

