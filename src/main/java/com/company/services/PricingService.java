package com.company.services;

import com.company.models.Client;
import com.company.models.ProductType;
import com.company.models.ProfessionalClient;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;

@Service
public class PricingService {

    private final EnumMap<ProductType, BigDecimal> individualPrices = new EnumMap<>(ProductType.class);
    private final EnumMap<ProductType, BigDecimal> professionalLargePrices = new EnumMap<>(ProductType.class);
    private final EnumMap<ProductType, BigDecimal> professionalSmallPrices = new EnumMap<>(ProductType.class);

    public PricingService() {
        populateDefaultPrices();
    }

    // Optional constructor for injecting maps (useful for tests or external configuration)
    public PricingService(Map<ProductType, BigDecimal> individual,
                          Map<ProductType, BigDecimal> proLarge,
                          Map<ProductType, BigDecimal> proSmall) {
        this.individualPrices.putAll(individual);
        this.professionalLargePrices.putAll(proLarge);
        this.professionalSmallPrices.putAll(proSmall);
    }

    public BigDecimal calculateUnitPrice(Client client, ProductType productType) {
        return switch (client.getType()) {
            case INDIVIDUAL -> getPriceFromMap(individualPrices, productType);
            case PROFESSIONAL -> getProfessionalPrice((ProfessionalClient) client, productType);
        };
    }

    private BigDecimal getProfessionalPrice(ProfessionalClient client, ProductType productType) {
        return client.isLargeCompany()
                ? getPriceFromMap(professionalLargePrices, productType)
                : getPriceFromMap(professionalSmallPrices, productType);
    }

    private BigDecimal getPriceFromMap(Map<ProductType, BigDecimal> map, ProductType productType) {
        BigDecimal price = map.get(productType);
        if (price == null) {
            throw new IllegalArgumentException("No price configured for product: " + productType);
        }
        return price;
    }

    private void populateDefaultPrices() {
        //here we can pull prices from a database or configuration file
        individualPrices.put(ProductType.HIGH_END_PHONE, BigDecimal.valueOf(1500));
        individualPrices.put(ProductType.MID_RANGE_PHONE, BigDecimal.valueOf(800));
        individualPrices.put(ProductType.LAPTOP, BigDecimal.valueOf(1200));

        professionalLargePrices.put(ProductType.HIGH_END_PHONE, BigDecimal.valueOf(1000));
        professionalLargePrices.put(ProductType.MID_RANGE_PHONE, BigDecimal.valueOf(550));
        professionalLargePrices.put(ProductType.LAPTOP, BigDecimal.valueOf(900));

        professionalSmallPrices.put(ProductType.HIGH_END_PHONE, BigDecimal.valueOf(1150));
        professionalSmallPrices.put(ProductType.MID_RANGE_PHONE, BigDecimal.valueOf(600));
        professionalSmallPrices.put(ProductType.LAPTOP, BigDecimal.valueOf(1000));
    }
}