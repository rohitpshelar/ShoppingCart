package com.company.services;


import com.company.models.Client;
import com.company.models.ProductType;
import com.company.models.ProfessionalClient;

import java.math.BigDecimal;

public class PricingService {

    private static final BigDecimal HIGH_END_PHONE_INDIVIDUAL = BigDecimal.valueOf(1500);
    private static final BigDecimal MID_RANGE_PHONE_INDIVIDUAL = BigDecimal.valueOf(800);
    private static final BigDecimal LAPTOP_INDIVIDUAL = BigDecimal.valueOf(1200);

    private static final BigDecimal HIGH_END_PHONE_PRO_LARGE = BigDecimal.valueOf(1000);
    private static final BigDecimal MID_RANGE_PHONE_PRO_LARGE = BigDecimal.valueOf(550);
    private static final BigDecimal LAPTOP_PRO_LARGE = BigDecimal.valueOf(900);

    private static final BigDecimal HIGH_END_PHONE_PRO_SMALL = BigDecimal.valueOf(1150);
    private static final BigDecimal MID_RANGE_PHONE_PRO_SMALL = BigDecimal.valueOf(600);
    private static final BigDecimal LAPTOP_PRO_SMALL = BigDecimal.valueOf(1000);

    public BigDecimal calculateUnitPrice(Client client, ProductType productType) {
        return switch (client.getType()) {
            case INDIVIDUAL -> getIndividualPrice(productType);
            case PROFESSIONAL -> getProfessionalPrice((ProfessionalClient) client, productType);
        };
    }

    private BigDecimal getIndividualPrice(ProductType productType) {
        return switch (productType) {
            case HIGH_END_PHONE -> HIGH_END_PHONE_INDIVIDUAL;
            case MID_RANGE_PHONE -> MID_RANGE_PHONE_INDIVIDUAL;
            case LAPTOP -> LAPTOP_INDIVIDUAL;
        };
    }

    private BigDecimal getProfessionalPrice(ProfessionalClient client, ProductType productType) {
        boolean isLargeCompany = client.isLargeCompany();

        return switch (productType) {
            case HIGH_END_PHONE -> isLargeCompany ?
                    HIGH_END_PHONE_PRO_LARGE : HIGH_END_PHONE_PRO_SMALL;
            case MID_RANGE_PHONE -> isLargeCompany ?
                    MID_RANGE_PHONE_PRO_LARGE : MID_RANGE_PHONE_PRO_SMALL;
            case LAPTOP -> isLargeCompany ?
                    LAPTOP_PRO_LARGE : LAPTOP_PRO_SMALL;
        };
    }
}
