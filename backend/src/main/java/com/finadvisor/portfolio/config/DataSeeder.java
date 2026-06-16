package com.finadvisor.portfolio.config;

import com.finadvisor.portfolio.document.AdvisorNoteDocument;
import com.finadvisor.portfolio.entity.Client;
import com.finadvisor.portfolio.entity.Portfolio;
import com.finadvisor.portfolio.entity.PortfolioHolding;
import com.finadvisor.portfolio.entity.ProductType;
import com.finadvisor.portfolio.entity.RiskLevel;
import com.finadvisor.portfolio.entity.RiskProfile;
import com.finadvisor.portfolio.repository.AdvisorNoteRepository;
import com.finadvisor.portfolio.repository.ClientRepository;
import java.math.BigDecimal;
import java.time.Instant;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(ClientRepository clientRepository, AdvisorNoteRepository advisorNoteRepository) {
        return args -> {
            if (clientRepository.count() > 0) {
                return;
            }

            Client john = createClient(
                    "John",
                    "Lim",
                    "john.lim@example.com",
                    "+60122223333",
                    RiskLevel.MODERATE,
                    "Retirement planning",
                    15);
            addHolding(john.getPortfolio(), "Malaysia Dividend Fund", ProductType.FUND, "45000.00", "45.00");
            addHolding(john.getPortfolio(), "Global Bond ETF", ProductType.ETF, "30000.00", "30.00");
            addHolding(john.getPortfolio(), "Cash Reserve", ProductType.CASH, "25000.00", "25.00");

            Client mei = createClient(
                    "Mei",
                    "Wong",
                    "mei.wong@example.com",
                    "+60128889999",
                    RiskLevel.CONSERVATIVE,
                    "Capital preservation",
                    5);
            addHolding(mei.getPortfolio(), "Investment Grade Bond Fund", ProductType.FUND, "60000.00", "75.00");
            addHolding(mei.getPortfolio(), "Money Market Fund", ProductType.FUND, "20000.00", "25.00");

            Client arun = createClient(
                    "Arun",
                    "Raj",
                    "arun.raj@example.com",
                    "+60167778888",
                    RiskLevel.AGGRESSIVE,
                    "Long-term growth",
                    20);
            addHolding(arun.getPortfolio(), "US Technology ETF", ProductType.ETF, "70000.00", "70.00");
            addHolding(arun.getPortfolio(), "Emerging Markets Fund", ProductType.FUND, "30000.00", "30.00");

            clientRepository.save(john);
            clientRepository.save(mei);
            clientRepository.save(arun);

            advisorNoteRepository.save(new AdvisorNoteDocument(null, john.getId(), "Reviewed retirement income gap and rebalancing options.", Instant.now().minusSeconds(86400)));
            advisorNoteRepository.save(new AdvisorNoteDocument(null, john.getId(), "Client is comfortable with moderate volatility.", Instant.now()));
            advisorNoteRepository.save(new AdvisorNoteDocument(null, mei.getId(), "Prefers lower-risk products and predictable income.", Instant.now()));
            advisorNoteRepository.save(new AdvisorNoteDocument(null, arun.getId(), "Interested in higher growth exposure over a long horizon.", Instant.now()));
        };
    }

    private Client createClient(
            String firstName,
            String lastName,
            String email,
            String phone,
            RiskLevel riskLevel,
            String investmentGoal,
            int timeHorizonYears) {
        Client client = new Client();
        client.setFirstName(firstName);
        client.setLastName(lastName);
        client.setEmail(email);
        client.setPhone(phone);

        RiskProfile riskProfile = new RiskProfile();
        riskProfile.setRiskLevel(riskLevel);
        riskProfile.setInvestmentGoal(investmentGoal);
        riskProfile.setTimeHorizonYears(timeHorizonYears);
        client.setRiskProfile(riskProfile);

        Portfolio portfolio = new Portfolio();
        client.setPortfolio(portfolio);
        return client;
    }

    private void addHolding(Portfolio portfolio, String productName, ProductType productType, String marketValue, String allocationPercentage) {
        PortfolioHolding holding = new PortfolioHolding();
        holding.setProductName(productName);
        holding.setProductType(productType);
        holding.setMarketValue(new BigDecimal(marketValue));
        holding.setAllocationPercentage(new BigDecimal(allocationPercentage));
        portfolio.addHolding(holding);
    }
}

