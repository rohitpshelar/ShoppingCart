package com.company.services;

import com.company.models.Client;
import com.company.models.ClientType;
import com.company.models.ProductType;
import com.company.models.ProfessionalClient;

import java.math.BigDecimal;
import java.util.Map;

public class ProfessionalPricingStrategy implements PricingStrategy {

    private final Map<ProductType, BigDecimal> smallCompanyPrices;
    private final Map<ProductType, BigDecimal> largeCompanyPrices;
    private final BigDecimal revenueThreshold;

    public ProfessionalPricingStrategy(
            Map<ProductType, BigDecimal> smallCompanyPrices,
            Map<ProductType, BigDecimal> largeCompanyPrices,
            BigDecimal revenueThreshold) {
        this.smallCompanyPrices = smallCompanyPrices;
        this.largeCompanyPrices = largeCompanyPrices;
        this.revenueThreshold = revenueThreshold;
    }

    @Override
    public BigDecimal calculatePrice(ProductType productType, Client client) {
        if (!supports(client)) {
            throw new IllegalArgumentException("Client not supported: " + client.getType());
        }

        ProfessionalClient professionalClient = (ProfessionalClient) client;

        if (professionalClient.isLargeCompany(revenueThreshold)) {
            return largeCompanyPrices.getOrDefault(productType, BigDecimal.ZERO);
        } else {
            return smallCompanyPrices.getOrDefault(productType, BigDecimal.ZERO);
        }
    }

    @Override
    public boolean supports(Client client) {
        return client.getType() == ClientType.PROFESSIONAL;
    }
}
