package com.company.services;


import com.company.models.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CartCalculatorTest {
    private final PricingConfiguration pricingConfiguration;
    private final PricingService pricingService;
    private final CartCalculator cartCalculator;

    CartCalculatorTest(PricingConfiguration pricingConfiguration) {
        this.pricingConfiguration = pricingConfiguration;
        this.pricingService = new PricingService(pricingConfiguration);
        this.cartCalculator = new CartCalculator(pricingService);
    }

    @Test
    void calculateTotal_emptyCart_returnsZero() {
        // Given
        Client client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);

        // When
        BigDecimal total = cartCalculator.calculateTotal(cart);

        // Then
        assertEquals(BigDecimal.ZERO, total);
    }

    @Test
    void calculateTotal_individualClientWithMultipleItems_returnsCorrectTotal() {
        // Given
        Client client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client, List.of(
                new CartItem(ProductType.HIGH_END_PHONE, 2),
                new CartItem(ProductType.LAPTOP, 1)
        ));

        // When
        BigDecimal total = cartCalculator.calculateTotal(cart);

        // Then
        // (2 * 1500) + (1 * 1200) = 3000 + 1200 = 4200
        assertEquals(BigDecimal.valueOf(4200), total);
    }

    @Test
    void calculateTotal_professionalSmallCompany_returnsCorrectTotal() {
        // Given
        Client client = new ProfessionalClient("PRO001", "SmallCorp",
                Optional.empty(), "123", BigDecimal.valueOf(5_000_000));
        ShoppingCart cart = new ShoppingCart(client, List.of(
                new CartItem(ProductType.HIGH_END_PHONE, 3),
                new CartItem(ProductType.MID_RANGE_PHONE, 2),
                new CartItem(ProductType.LAPTOP, 1)
        ));

        // When
        BigDecimal total = cartCalculator.calculateTotal(cart);

        // Then
        // (3 * 1150) + (2 * 600) + (1 * 1000) = 3450 + 1200 + 1000 = 5650
        assertEquals(BigDecimal.valueOf(5650), total);
    }

    @Test
    void calculateTotal_professionalLargeCompany_returnsCorrectTotal() {
        // Given
        Client client = new ProfessionalClient("PRO002", "BigCorp",
                Optional.empty(), "456", BigDecimal.valueOf(15_000_000));
        ShoppingCart cart = new ShoppingCart(client, List.of(
                new CartItem(ProductType.HIGH_END_PHONE, 5),
                new CartItem(ProductType.LAPTOP, 2)
        ));

        // When
        BigDecimal total = cartCalculator.calculateTotal(cart);

        // Then
        // (5 * 1000) + (2 * 900) = 5000 + 1800 = 6800
        assertEquals(BigDecimal.valueOf(6800), total);
    }
}