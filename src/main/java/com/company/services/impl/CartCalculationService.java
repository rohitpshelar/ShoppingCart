package com.company.services.impl;

import com.company.models.ShoppingCart;
import com.company.services.CalculateCartUseCase;
import com.company.repository.CartCalculationPort;
import com.company.services.CartCalculator;
import com.company.services.PricingService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CartCalculationService implements CalculateCartUseCase {

    private final CartCalculator cartCalculator;

    public CartCalculationService(CartCalculationPort cartCalculationPort) {
        this.cartCalculator = new CartCalculator(new PricingService());
    }

    @Override
    public BigDecimal calculateTotal(ShoppingCart cart) {

        return cartCalculator.calculateTotal(cart);
    }
}