package com.company.services;

import com.company.models.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PricingServiceTest {
    private final PricingConfiguration pricingConfiguration;
    private final PricingService pricingService;

    PricingServiceTest(PricingConfiguration pricingConfiguration) {
        this.pricingConfiguration = pricingConfiguration;
        this.pricingService = new PricingService(pricingConfiguration);
    }

    @Test
    void calculateUnitPrice_individualClient_returnsCorrectPrices() {
        // Given
        Client individual = new IndividualClient("IND001", "John", "Doe");

        // Then
        assertEquals(BigDecimal.valueOf(1500),
                pricingService.calculateUnitPrice(individual, ProductType.HIGH_END_PHONE));
        assertEquals(BigDecimal.valueOf(800),
                pricingService.calculateUnitPrice(individual, ProductType.MID_RANGE_PHONE));
        assertEquals(BigDecimal.valueOf(1200),
                pricingService.calculateUnitPrice(individual, ProductType.LAPTOP));
    }

    @ParameterizedTest
    @MethodSource("provideProfessionalClients")
    void calculateUnitPrice_professionalClient_returnsCorrectPrices(
            ProfessionalClient client,
            BigDecimal expectedHighEndPrice,
            BigDecimal expectedMidRangePrice,
            BigDecimal expectedLaptopPrice) {

        // Then
        assertEquals(expectedHighEndPrice,
                pricingService.calculateUnitPrice(client, ProductType.HIGH_END_PHONE));
        assertEquals(expectedMidRangePrice,
                pricingService.calculateUnitPrice(client, ProductType.MID_RANGE_PHONE));
        assertEquals(expectedLaptopPrice,
                pricingService.calculateUnitPrice(client, ProductType.LAPTOP));
    }

    private static Stream<Arguments> provideProfessionalClients() {
        return Stream.of(
                // Small company (revenue <= 10M)
                Arguments.of(
                        new ProfessionalClient("PRO001", "SmallCorp", Optional.empty(),
                                "123", BigDecimal.valueOf(5_000_000)),
                        BigDecimal.valueOf(1150), // High-end phone
                        BigDecimal.valueOf(600),  // Mid-range phone
                        BigDecimal.valueOf(1000)  // Laptop
                ),
                // Large company (revenue > 10M)
                Arguments.of(
                        new ProfessionalClient("PRO002", "BigCorp", Optional.empty(),
                                "456", BigDecimal.valueOf(15_000_000)),
                        BigDecimal.valueOf(1000), // High-end phone
                        BigDecimal.valueOf(550),  // Mid-range phone
                        BigDecimal.valueOf(900)   // Laptop
                )
        );
    }
}