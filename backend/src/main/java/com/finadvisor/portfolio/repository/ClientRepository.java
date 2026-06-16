package com.finadvisor.portfolio.repository;

import com.finadvisor.portfolio.entity.Client;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {

    @EntityGraph(attributePaths = {"riskProfile", "portfolio", "portfolio.holdings"})
    List<Client> findAllByOrderByLastNameAscFirstNameAsc();

    @EntityGraph(attributePaths = {"riskProfile", "portfolio", "portfolio.holdings"})
    Optional<Client> findWithRiskProfileAndPortfolioById(Long id);
}

