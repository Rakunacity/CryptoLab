package com.cryptolab.dto;

import java.math.BigDecimal;
import java.util.List;

import com.cryptolab.persistence.entity.PortfolioHoldingEntity;

import lombok.Builder;

@Builder
public record PortfolioResponse(
        Long id,
        BigDecimal cashBalance,
        Long ownerId,
        List<PortfolioAssetResponse> holdings) {
}
