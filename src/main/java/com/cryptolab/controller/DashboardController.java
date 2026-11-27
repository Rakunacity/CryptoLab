package com.cryptolab.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cryptolab.dto.DashboardAssetResponse;
import com.cryptolab.dto.PortfolioResponse;
import com.cryptolab.persistence.entity.PortfolioEntity;
import com.cryptolab.service.DashboardService;
import com.cryptolab.service.PortfolioPersistenceService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;
    private final PortfolioPersistenceService portfolioService;

    public DashboardController(DashboardService dashboardService, PortfolioPersistenceService portfolioService) {
        this.dashboardService = dashboardService;
        this.portfolioService = portfolioService;
    }

    @GetMapping("/assets")
    public List<DashboardAssetResponse> getAssets() {
        return dashboardService.getAssets();
    }

    @GetMapping("/portfolio")
    public PortfolioResponse getPortfolio(Long ownerId) {
        PortfolioEntity portfolio= portfolioService.getOrCreatePortfolio(ownerId);
        return new PortfolioResponse(
            portfolio.getId(),
            portfolio.getCashBalance(),
            portfolio.getOwnerName(),
            portfolio.getHoldings()
        );
    }
}