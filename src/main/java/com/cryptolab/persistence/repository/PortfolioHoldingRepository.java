package com.cryptolab.persistence.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cryptolab.persistence.entity.PortfolioHoldingEntity;

public interface PortfolioHoldingRepository extends JpaRepository<PortfolioHoldingEntity, Long> {

    List<PortfolioHoldingEntity> findByAssetSymbolIgnoreCase(String assetSymbol);

    @Query("""
                SELECT h.amount FROM
                PortfolioHoldingEntity h
                WHERE h.portfolio.id = :portfolioId
                AND LOWER(h.assetSymbol) = LOWER(:assetSymbol)
            """)

    Optional<BigDecimal> findCryptoAmount(
            @Param("portfolioId") Long portfolioId,
            @Param("assetSymbol") String assetSymbol);


    @Query("""
                SELECT h.asset_symbol, h.amount FROM
                PortfolioHoldingEntity h
                WHERE h.portfolio.owner_id = :ownerId
            """)

    List<PortfolioHoldingEntity> findByOwnerId(
                    @Param("ownerId") Long ownerId
    );

}