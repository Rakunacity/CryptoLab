package com.cryptolab.service;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cryptolab.persistence.entity.PortfolioEntity;
import com.cryptolab.persistence.repository.PortfolioHoldingRepository;
import com.cryptolab.persistence.repository.PortfolioRepository;
import static com.cryptolab.Utils.bd;

@Service
public class PortfolioPersistenceService {

    private final PortfolioRepository portfolioRepository;
    private final PortfolioHoldingRepository holdingRepository;

    public PortfolioPersistenceService(PortfolioRepository portfolioRepository, PortfolioHoldingRepository holdingRepository) {
        this.portfolioRepository = portfolioRepository;
        this.holdingRepository = holdingRepository;
    }

    public BigDecimal getCryptoAmount (Long userId, String symbol) {
        return this.holdingRepository.findByPortfolioIdAndAssetSymbolIgnoreCase(userId, symbol);
    }

    public PortfolioEntity getOrCreatePortfolio(Long ownerId) {
        Optional<PortfolioEntity> portfolioOptional = this.portfolioRepository.findByOwnerId(ownerId);
        if (portfolioOptional.isEmpty()) {
            BigDecimal startingCash = bd("10000");
            String ownerName = Constants.DEMO_USER_NAME;
            return portfolioRepository.save(new PortfolioEntity(ownerName, startingCash));
        } else {
            return portfolioOptional.get();
        }

    }
}
