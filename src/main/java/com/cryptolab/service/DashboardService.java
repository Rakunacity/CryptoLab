package com.cryptolab.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cryptolab.dto.DashboardAssetResponse;
import com.cryptolab.model.CryptoAsset;
import com.cryptolab.model.Market;
import com.cryptolab.persistence.entity.PortfolioEntity;

@Service
public class DashboardService {

    private final Market market;
    PortfolioPersistenceService portfolio;

    public DashboardService(Market market, PortfolioPersistenceService portfolio) {
        this.market = market;
        this.portfolio = portfolio;
    }

    public List<DashboardAssetResponse> getAssets() {
        PortfolioEntity userPortfolio = portfolio.getOrCreatePortfolio(Constants.DEMO_USER_ID);
        return market.getAllAssets().stream()
                .sorted(Comparator.comparing(CryptoAsset::getSymbol))
                .map(asset -> new DashboardAssetResponse(
                        asset.getSymbol(),
                        asset.getPrice(),
                        portfolio.getCryptoAmount(userPortfolio.getId(), asset.getSymbol())))
                .toList();
    }
}