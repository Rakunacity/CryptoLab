package com.cryptolab.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.cryptolab.dto.DashboardAssetResponse;
import com.cryptolab.model.CryptoAsset;
import com.cryptolab.model.Market;
import com.cryptolab.persistence.entity.PortfolioEntity;

class DashboardServiceTest {

    @Test
    void returnsSortedAssetsWithOwnedAmounts() {
        Market market = new Market();
        market.addAsset(new CryptoAsset("SOL", "Solana", new BigDecimal("150.00")));
        market.addAsset(new CryptoAsset("BTC", "Bitcoin", new BigDecimal("65000.25")));

        Long ownerId = 42L;
        Long portfolioId = 7L;
        PortfolioEntity portfolio = mock(PortfolioEntity.class);
        PortfolioPersistenceService portfolioPersistenceService = mock(PortfolioPersistenceService.class);
        when(portfolio.getId()).thenReturn(portfolioId);
        when(portfolioPersistenceService.getOrCreatePortfolio(ownerId)).thenReturn(portfolio);
        when(portfolioPersistenceService.getCryptoAmount(portfolioId, "BTC")).thenReturn(BigDecimal.ZERO);
        when(portfolioPersistenceService.getCryptoAmount(portfolioId, "SOL")).thenReturn(new BigDecimal("12.00"));

        DashboardService dashboardService = new DashboardService(market, portfolioPersistenceService);

        List<DashboardAssetResponse> assets = dashboardService.getAssets(ownerId);

        assertEquals(2, assets.size());
        assertEquals("BTC", assets.get(0).asset());
        assertEquals(0, BigDecimal.ZERO.compareTo(assets.get(0).youOwn()));
        assertEquals("SOL", assets.get(1).asset());
        assertEquals(0, new BigDecimal("12.00").compareTo(assets.get(1).youOwn()));
    }
}