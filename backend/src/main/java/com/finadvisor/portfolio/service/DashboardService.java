package com.finadvisor.portfolio.service;

import com.finadvisor.portfolio.dto.DashboardResponse;
import com.finadvisor.portfolio.entity.Client;
import com.finadvisor.portfolio.entity.RiskLevel;
import com.finadvisor.portfolio.repository.ClientRepository;
import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DashboardService {

    private final ClientRepository clientRepository;

    public DashboardService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Transactional(readOnly = true)
    public DashboardResponse getDashboard() {
        List<Client> clients = clientRepository.findAllByOrderByLastNameAscFirstNameAsc();
        BigDecimal totalPortfolioValue = clients.stream()
                .map(client -> client.getPortfolio().totalValue())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<RiskLevel, Long> riskProfileSummary = new EnumMap<>(RiskLevel.class);
        for (RiskLevel riskLevel : RiskLevel.values()) {
            riskProfileSummary.put(riskLevel, 0L);
        }
        clients.forEach(client -> riskProfileSummary.compute(
                client.getRiskProfile().getRiskLevel(),
                (riskLevel, count) -> count == null ? 1L : count + 1L));

        return new DashboardResponse(clients.size(), totalPortfolioValue, riskProfileSummary);
    }
}

