package com.company.services;


import com.company.models.Client;
import com.company.models.ClientType;
import com.company.models.ProductType;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public record PricingConfiguration(
        Map<ProductType, Map<ClientType, BigDecimal>> productPricing,
        Map<ClientType, PricingStrategy> clientPricingStrategies
) {

    public BigDecimal getPrice(ProductType productType, ClientType clientType) {
        return productPricing.getOrDefault(productType, Map.of())
                .getOrDefault(clientType, BigDecimal.ZERO);
    }

    public PricingStrategy getPricingStrategy(ClientType clientType) {
        return clientPricingStrategies.get(clientType);
    }
}