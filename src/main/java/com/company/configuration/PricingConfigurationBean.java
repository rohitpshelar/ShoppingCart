package com.company.configuration;



import com.company.models.ClientType;
import com.company.models.ProductType;
import com.company.services.PricingConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;

@Configuration
public class PricingConfigurationBean {

    @Bean
    public PricingConfiguration pricingConfiguration() {
        // Define product pricing matrix
        Map<ProductType, Map<ClientType, BigDecimal>> productPricing = new EnumMap<>(ProductType.class);

        // High-end phone pricing
        Map<ClientType, BigDecimal> highEndPhonePrices = Map.of(
                ClientType.INDIVIDUAL, BigDecimal.valueOf(1500),
                ClientType.PROFESSIONAL_SMALL, BigDecimal.valueOf(1150),
                ClientType.PROFESSIONAL_LARGE, BigDecimal.valueOf(1000)
        );
        productPricing.put(ProductType.HIGH_END_PHONE, highEndPhonePrices);

        // Mid-range phone pricing
        Map<ClientType, BigDecimal> midRangePhonePrices = Map.of(
                ClientType.INDIVIDUAL, BigDecimal.valueOf(800),
                ClientType.PROFESSIONAL_SMALL, BigDecimal.valueOf(600),
                ClientType.PROFESSIONAL_LARGE, BigDecimal.valueOf(550)
        );
        productPricing.put(ProductType.MID_RANGE_PHONE, midRangePhonePrices);

        // Laptop pricing
        Map<ClientType, BigDecimal> laptopPrices = Map.of(
                ClientType.INDIVIDUAL, BigDecimal.valueOf(1200),
                ClientType.PROFESSIONAL_SMALL, BigDecimal.valueOf(1000),
                ClientType.PROFESSIONAL_LARGE, BigDecimal.valueOf(900)
        );
        productPricing.put(ProductType.LAPTOP, laptopPrices);

        return new PricingConfiguration(productPricing, Map.of());
    }
}