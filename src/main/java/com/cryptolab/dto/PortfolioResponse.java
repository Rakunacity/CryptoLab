package com.cryptolab.dto;

import java.math.BigDecimal;
import java.util.List;

import com.cryptolab.persistence.entity.PortfolioHoldingEntity;

public record PortfolioResponse(
        Long id,
        BigDecimal cashBalance,
        Long ownerId,
        List<PortfolioHoldingEntity> holdings) {
}
