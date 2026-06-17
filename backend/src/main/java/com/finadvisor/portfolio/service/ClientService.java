package com.finadvisor.portfolio.service;

import com.finadvisor.portfolio.dto.ClientDetailResponse;
import com.finadvisor.portfolio.dto.ClientRequest;
import com.finadvisor.portfolio.dto.ClientSummaryResponse;
import com.finadvisor.portfolio.dto.HoldingRequest;
import com.finadvisor.portfolio.dto.HoldingResponse;
import com.finadvisor.portfolio.entity.Client;
import com.finadvisor.portfolio.entity.Portfolio;
import com.finadvisor.portfolio.entity.PortfolioHolding;
import com.finadvisor.portfolio.entity.RiskProfile;
import com.finadvisor.portfolio.exception.ResourceNotFoundException;
import com.finadvisor.portfolio.repository.ClientRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final AdvisorNoteService advisorNoteService;
    private final ClientMapper clientMapper;

    public ClientService(ClientRepository clientRepository, AdvisorNoteService advisorNoteService, ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.advisorNoteService = advisorNoteService;
        this.clientMapper = clientMapper;
    }

    @Transactional(readOnly = true)
    public List<ClientSummaryResponse> listClients() {
        return clientRepository.findAllByOrderByLastNameAscFirstNameAsc()
                .stream()
                .map(clientMapper::toSummary)
                .toList();
    }

    @Transactional
    public ClientDetailResponse createClient(ClientRequest request) {
        Client client = new Client();
        applyClientRequest(client, request);
        client.setPortfolio(new Portfolio());
        Client savedClient = clientRepository.save(client);
        return clientMapper.toDetail(savedClient, List.of());
    }

    @Transactional(readOnly = true)
    public ClientDetailResponse getClient(Long id) {
        Client client = getClientEntity(id);
        return clientMapper.toDetail(client, advisorNoteService.getLatestNotes(id));
    }

    @Transactional
    public ClientDetailResponse updateClient(Long id, ClientRequest request) {
        Client client = getClientEntity(id);
        applyClientRequest(client, request);
        Client savedClient = clientRepository.save(client);
        return clientMapper.toDetail(savedClient, advisorNoteService.getLatestNotes(id));
    }

    @Transactional
    public HoldingResponse addHolding(Long id, HoldingRequest request) {
        Client client = getClientEntity(id);
        Portfolio portfolio = client.getPortfolio();
        if (portfolio == null) {
            portfolio = new Portfolio();
            client.setPortfolio(portfolio);
        }

        PortfolioHolding holding = new PortfolioHolding();
        holding.setProductName(request.productName());
        holding.setProductType(request.productType());
        holding.setMarketValue(request.marketValue());
        holding.setAllocationPercentage(request.allocationPercentage());
        portfolio.addHolding(holding);
        clientRepository.save(client);
        return clientMapper.toHolding(holding);
    }
    
    @Transactional
    public void deleteClientHolding(Long id, Long holdingId) {
        Client client = getClientEntity(id);
        Portfolio portfolio = client.getPortfolio();
        List<PortfolioHolding> holdings = portfolio.getHoldings();
        holdings.removeIf(holding -> holding.getId() == holdingId);
        portfolio.setHoldings(holdings);
    }

    @Transactional(readOnly = true)
    public void ensureClientExists(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new ResourceNotFoundException("Client not found: " + id);
        }
    }

    private Client getClientEntity(Long id) {
        return clientRepository.findWithRiskProfileAndPortfolioById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found: " + id));
    }

    private void applyClientRequest(Client client, ClientRequest request) {
        client.setFirstName(request.firstName());
        client.setLastName(request.lastName());
        client.setEmail(request.email());
        client.setPhone(request.phone());

        RiskProfile riskProfile = client.getRiskProfile();
        if (riskProfile == null) {
            riskProfile = new RiskProfile();
        }
        riskProfile.setRiskLevel(request.riskProfile().riskLevel());
        riskProfile.setInvestmentGoal(request.riskProfile().investmentGoal());
        riskProfile.setTimeHorizonYears(request.riskProfile().timeHorizonYears());
        client.setRiskProfile(riskProfile);
    }
}

