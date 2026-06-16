package com.finadvisor.portfolio.service;

import com.finadvisor.portfolio.dto.AdvisorNoteResponse;
import com.finadvisor.portfolio.dto.ClientDetailResponse;
import com.finadvisor.portfolio.dto.ClientSummaryResponse;
import com.finadvisor.portfolio.dto.HoldingResponse;
import com.finadvisor.portfolio.dto.RiskProfileResponse;
import com.finadvisor.portfolio.entity.Client;
import com.finadvisor.portfolio.entity.Portfolio;
import com.finadvisor.portfolio.entity.PortfolioHolding;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public ClientSummaryResponse toSummary(Client client) {
        return new ClientSummaryResponse(
                client.getId(),
                client.getFirstName(),
                client.getLastName(),
                client.getEmail(),
                client.getPhone(),
                client.getRiskProfile().getRiskLevel(),
                totalValue(client.getPortfolio()));
    }

    public ClientDetailResponse toDetail(Client client, List<AdvisorNoteResponse> latestNotes) {
        return new ClientDetailResponse(
                client.getId(),
                client.getFirstName(),
                client.getLastName(),
                client.getEmail(),
                client.getPhone(),
                new RiskProfileResponse(
                        client.getRiskProfile().getRiskLevel(),
                        client.getRiskProfile().getInvestmentGoal(),
                        client.getRiskProfile().getTimeHorizonYears()),
                totalValue(client.getPortfolio()),
                client.getPortfolio().getHoldings().stream().map(this::toHolding).toList(),
                latestNotes);
    }

    public HoldingResponse toHolding(PortfolioHolding holding) {
        return new HoldingResponse(
                holding.getId(),
                holding.getProductName(),
                holding.getProductType(),
                holding.getMarketValue(),
                holding.getAllocationPercentage());
    }

    private BigDecimal totalValue(Portfolio portfolio) {
        if (portfolio == null) {
            return BigDecimal.ZERO;
        }
        return portfolio.totalValue();
    }
}

