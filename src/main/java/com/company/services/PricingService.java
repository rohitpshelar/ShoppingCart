package com.company.services;

import com.company.models.Client;
import com.company.models.ClientType;
import com.company.models.ProductType;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class PricingService {

    private final Map<ClientType, PricingStrategy> pricingStrategies = new HashMap<>();
    private final PricingConfiguration pricingConfiguration;

    @Value("${pricing.revenue.threshold:10000000}")
    private BigDecimal revenueThreshold;

    public PricingService(PricingConfiguration pricingConfiguration) {
        this.pricingConfiguration = pricingConfiguration;
    }

    @PostConstruct
    public void initialize() {
        initializePricingStrategies();
    }

    private void initializePricingStrategies() {
        // Initialize Individual Pricing Strategy
        Map<ProductType, BigDecimal> individualPrices = pricingConfiguration.productPricing()
                .entrySet().stream()
                .collect(HashMap::new,
                        (map, entry) -> {
                            BigDecimal price = entry.getValue().get(ClientType.INDIVIDUAL);
                            if (price != null) {
                                map.put(entry.getKey(), price);
                            }
                        },
                        HashMap::putAll);

        pricingStrategies.put(ClientType.INDIVIDUAL,
                new IndividualPricingStrategy(individualPrices));

        // Initialize Professional Pricing Strategy
        Map<ProductType, BigDecimal> smallCompanyPrices = new HashMap<>();
        Map<ProductType, BigDecimal> largeCompanyPrices = new HashMap<>();

        pricingConfiguration.productPricing().forEach((productType, clientPrices) -> {
            BigDecimal smallPrice = clientPrices.get(ClientType.PROFESSIONAL_SMALL);
            BigDecimal largePrice = clientPrices.get(ClientType.PROFESSIONAL_LARGE);

            if (smallPrice != null) {
                smallCompanyPrices.put(productType, smallPrice);
            }
            if (largePrice != null) {
                largeCompanyPrices.put(productType, largePrice);
            }
        });

        pricingStrategies.put(ClientType.PROFESSIONAL,
                new ProfessionalPricingStrategy(smallCompanyPrices, largeCompanyPrices, revenueThreshold));
    }

    public BigDecimal calculateUnitPrice(Client client, ProductType productType) {
        PricingStrategy strategy = getStrategyForClient(client)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No pricing strategy found for client type: " + client.getType()));

        return strategy.calculatePrice(productType, client);
    }

    public void addPricingStrategy(ClientType clientType, PricingStrategy strategy) {
        pricingStrategies.put(clientType, strategy);
    }

    public void updateProductPrice(ProductType productType, ClientType clientType, BigDecimal price) {
        pricingConfiguration.productPricing()
                .computeIfAbsent(productType, k -> new HashMap<>())
                .put(clientType, price);

        // Reinitialize strategies with updated prices
        initializePricingStrategies();
    }

    public List<ProductType> getAvailableProducts() {
        return pricingConfiguration.productPricing().keySet().stream()
                .sorted()
                .toList();
    }

    public Map<ClientType, BigDecimal> getProductPrices(ProductType productType) {
        return new HashMap<>(pricingConfiguration.productPricing()
                .getOrDefault(productType, Map.of()));
    }

    public void addNewProduct(ProductType productType, Map<ClientType, BigDecimal> prices) {
        pricingConfiguration.productPricing().put(productType, new HashMap<>(prices));
        initializePricingStrategies();
    }

    private Optional<PricingStrategy> getStrategyForClient(Client client) {
        initializePricingStrategies();
        return pricingStrategies.values().stream()
                .filter(strategy -> strategy.supports(client))
                .findFirst();
    }
}