package com.cryptolab.dto;

import java.math.BigDecimal;

public record PortfolioAssetResponse(
        String asset,
        BigDecimal amount) {
}
