package com.cryptolab.service;

import java.lang.foreign.Linker.Option;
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

    public BigDecimal getCryptoAmount (Long portfolioId, String symbol) {
         Optional<BigDecimal> amountOptional = this.holdingRepository.findCryptoAmount(portfolioId, symbol);

         if(!amountOptional.isEmpty()) {
            return amountOptional.get();
         }

         return null;
    }

    public PortfolioEntity getOrCreatePortfolio(Long ownerId) {
        Optional<PortfolioEntity> portfolioOptional = this.portfolioRepository.findByOwnerId(ownerId);
        if (portfolioOptional.isEmpty()) {
            BigDecimal startingCash = bd("10000");
            return portfolioRepository.save(new PortfolioEntity(ownerId, startingCash));
        } else {
            return portfolioOptional.get();
        }

    }
}
