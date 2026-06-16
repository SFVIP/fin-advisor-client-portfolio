package com.finadvisor.portfolio.repository;

import com.finadvisor.portfolio.entity.PortfolioHolding;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PortfolioHoldingRepository extends JpaRepository<PortfolioHolding, Long> {
}

