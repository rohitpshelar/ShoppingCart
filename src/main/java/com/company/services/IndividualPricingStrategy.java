package com.company.services;

import com.company.models.Client;
import com.company.models.ClientType;
import com.company.models.ProductType;

import java.math.BigDecimal;
import java.util.Map;

public class IndividualPricingStrategy implements PricingStrategy {

    private final Map<ProductType, BigDecimal> prices;

    public IndividualPricingStrategy(Map<ProductType, BigDecimal> prices) {
        this.prices = prices;
    }

    @Override
    public BigDecimal calculatePrice(ProductType productType, Client client) {
        return prices.getOrDefault(productType, BigDecimal.ZERO);
    }

    @Override
    public boolean supports(Client client) {
        return client.getType() == ClientType.INDIVIDUAL;
    }
}