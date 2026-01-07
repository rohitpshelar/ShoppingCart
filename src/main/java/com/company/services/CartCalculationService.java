package com.company.services;

import com.company.models.ShoppingCart;
import com.company.ports.CalculateCartUseCase;
import com.company.ports.CartCalculationPort;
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