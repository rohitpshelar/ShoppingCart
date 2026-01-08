package com.company.services;


import com.company.models.*;
import com.company.repository.CartCalculationPort;
import com.company.services.impl.CartCalculationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CartCalculationServiceTest {


    @InjectMocks
    private CartCalculationService cartCalculationService;

    @InjectMocks
    private PricingConfiguration pricingConfiguration;

    public CartCalculationServiceTest(CartCalculationPort cartCalculationPort, PricingConfiguration pricingConfiguration) {
        this.pricingConfiguration = pricingConfiguration;
        this.cartCalculationService = new CartCalculationService(cartCalculationPort,pricingConfiguration);  }

    @Test
    void calculateTotal_validClient_returnsTotal() {
        // Given
        Client client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client, List.of(
                new CartItem(ProductType.HIGH_END_PHONE, 2),
                new CartItem(ProductType.LAPTOP, 1)
        ));

        // When
        BigDecimal total = cartCalculationService.calculateTotal(cart);

        // Then
        assertEquals(BigDecimal.valueOf(4200), total);
    }
}