package com.company.services;



import com.company.models.Client;
import com.company.models.ProductType;

import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal calculatePrice(ProductType productType, Client client);
    boolean supports(Client client);
}