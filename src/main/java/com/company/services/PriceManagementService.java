package com.company.services;


import com.company.models.ClientType;
import com.company.models.ProductType;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PriceManagementService {

    private final PricingService pricingService;
    private final Map<String, ProductPrice> productPriceCache = new ConcurrentHashMap<>();

    public PriceManagementService(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @PostConstruct
    public void initializeCache() {
        pricingService.getAvailableProducts().forEach(productType -> {
            Map<ClientType, BigDecimal> prices = pricingService.getProductPrices(productType);
            productPriceCache.put(productType.name(), new ProductPrice(productType, prices));
        });
    }

    public void updateProductPrice(ProductType productType, ClientType clientType, BigDecimal newPrice) {

        pricingService.updateProductPrice(productType, clientType, newPrice);

        // Update cache
        ProductPrice productPrice = productPriceCache.computeIfAbsent(
                productType.name(),
                k -> new ProductPrice(productType, Map.of())
        );
        productPrice.updatePrice(clientType, newPrice);

    }

    public void addNewProduct(ProductType productType, Map<ClientType, BigDecimal> initialPrices) {

        pricingService.addNewProduct(productType, initialPrices);

        productPriceCache.put(productType.name(), new ProductPrice(productType, initialPrices));

    }

    public Map<String, ProductPrice> getAllProductPrices() {
        return Map.copyOf(productPriceCache);
    }

    public ProductPrice getProductPrice(ProductType productType) {
        return productPriceCache.get(productType.name());
    }

    public record ProductPrice(
            ProductType productType,
            Map<ClientType, BigDecimal> prices
    ) {
        public void updatePrice(ClientType clientType, BigDecimal newPrice) {
            prices.put(clientType, newPrice);
        }

        public BigDecimal getPrice(ClientType clientType) {
            return prices.getOrDefault(clientType, BigDecimal.ZERO);
        }
    }
}