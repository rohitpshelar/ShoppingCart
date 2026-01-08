package com.company.services;


import com.company.models.ShoppingCart;

import java.math.BigDecimal;

public interface CalculateCartUseCase {
    BigDecimal calculateTotal(ShoppingCart cart);
}