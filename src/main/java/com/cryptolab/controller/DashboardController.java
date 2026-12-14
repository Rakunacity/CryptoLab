package com.cryptolab.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cryptolab.dto.DashboardAssetResponse;
import com.cryptolab.dto.PortfolioResponse;
import com.cryptolab.service.DashboardService;
import com.cryptolab.service.PortfolioPersistenceService;
import com.cryptolab.service.TradingPersistenceService;
import com.cryptolab.service.TradingService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;
    private final PortfolioPersistenceService portfolioPersistenceService;
    private final TradingPersistenceService tradingPersistenceService;

    public DashboardController(DashboardService dashboardService,
        PortfolioPersistenceService portfolioPersistenceService,
        TradingPersistenceService tradingPersistenceService
    ) {
        this.dashboardService = dashboardService;
        this.portfolioPersistenceService = portfolioPersistenceService;
        this.tradingPersistenceService = tradingPersistenceService;
    }

    @GetMapping("/assets")
    public List<DashboardAssetResponse> getAssets(@RequestParam Long ownerId) {
        return dashboardService.getAssets(ownerId);
    }

    @GetMapping("/portfolio")
    public PortfolioResponse getPortfolio(@RequestParam Long ownerId) {
        return portfolioPersistenceService.getPortfolioResponse(ownerId);
    }

    @GetMapping("/buy")
    public Boolean buy(@RequestParam Long ownerId, String symbol, BigDecimal amount) {
        return tradingPersistenceService.buy(ownerId, symbol, amount);
    }
}