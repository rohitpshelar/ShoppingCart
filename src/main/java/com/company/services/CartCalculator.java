package com.company.services;

import com.company.models.CartItem;
import com.company.models.Client;
import com.company.models.ShoppingCart;

import java.math.BigDecimal;

public class CartCalculator {

    private final PricingService pricingService;

    public CartCalculator(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    public BigDecimal calculateTotal(ShoppingCart cart) {
        if (cart.isEmpty()) {
            return BigDecimal.ZERO;
        }

        return cart.items().stream()
                .map(item -> calculateItemTotal(cart.client(), item))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal calculateItemTotal(Client client, CartItem item) {
        BigDecimal unitPrice = pricingService.calculateUnitPrice(client, item.productType());
        return unitPrice.multiply(BigDecimal.valueOf(item.quantity()));
    }
}