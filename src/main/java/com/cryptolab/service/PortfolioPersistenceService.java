package com.cryptolab.service;

import java.math.BigDecimal;
import java.util.Optional;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cryptolab.dto.PortfolioAssetResponse;
import com.cryptolab.dto.PortfolioResponse;

import com.cryptolab.persistence.entity.PortfolioEntity;
import com.cryptolab.persistence.entity.PortfolioHoldingEntity;
import com.cryptolab.persistence.repository.PortfolioHoldingRepository;
import com.cryptolab.persistence.repository.PortfolioRepository;
import static com.cryptolab.Utils.bd;

@Service
public class PortfolioPersistenceService {

    private final PortfolioRepository portfolioRepository;
    private final PortfolioHoldingRepository holdingRepository;

    public PortfolioPersistenceService(PortfolioRepository portfolioRepository,
            PortfolioHoldingRepository holdingRepository) {
        this.portfolioRepository = portfolioRepository;
        this.holdingRepository = holdingRepository;
    }

    public BigDecimal getCryptoAmount(Long portfolioId, String symbol) {
        return this.holdingRepository.findCryptoAmount(portfolioId, symbol).orElse(BigDecimal.ZERO);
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

    @Transactional
    public PortfolioResponse getPortfolioResponse(Long ownerId) {
        List<PortfolioHoldingEntity> holdings = holdingRepository.findByOwnerId(ownerId);

        PortfolioEntity userPortfolio = getOrCreatePortfolio(Constants.DEMO_USER_ID);
        return PortfolioResponse.builder()
                .id(userPortfolio.getId())
                .cashBalance(userPortfolio.getCashBalance())
                .ownerId(userPortfolio.getOwnerId())
                .holdings(holdings.stream().map(
                        holding -> new PortfolioAssetResponse(
                                holding.getAssetSymbol(),
                                holding.getAmount()))
                        .toList())
                .build();
    }
}
