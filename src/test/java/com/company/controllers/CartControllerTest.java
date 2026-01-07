package com.company.controllers;


import com.company.models.CartItem;
import com.company.models.ProductType;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CartControllerIntegrationTest  {

    @Autowired
    protected MockMvc mockMvc;

    protected static final ObjectMapper objectMapper = new ObjectMapper();

    protected String asJsonString(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Nested
    class CalculateCartTotalTests {

        @Test
        void calculateTotal_individualClientWithValidCart_returnsCorrectTotal() throws Exception {
            // Given
            var request = new CartController.CartCalculationRequest(
                    "IND001",
                    List.of(
                            new CartItem(ProductType.HIGH_END_PHONE, 2),
                            new CartItem(ProductType.LAPTOP, 1)
                    )
            );

            // When & Then
            mockMvc.perform(post("/api/cart/calculate")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(asJsonString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.total", is(4200))); // 2*1500 + 1*1200
        }

        @Test
        void calculateTotal_professionalSmallCompany_returnsCorrectTotal() throws Exception {
            // Given
            var request = new CartController.CartCalculationRequest(
                    "PRO001",
                    List.of(
                            new CartItem(ProductType.HIGH_END_PHONE, 3),
                           new CartItem(ProductType.MID_RANGE_PHONE, 2),
                           new CartItem(ProductType.LAPTOP, 1)
                    )
            );

            // When & Then
            mockMvc.perform(post("/api/cart/calculate")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(asJsonString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.total", is(5650))); // 3*1150 + 2*600 + 1*1000
        }

        @Test
        void calculateTotal_professionalLargeCompany_returnsCorrectTotal() throws Exception {
            // Given
            var request = new CartController.CartCalculationRequest(
                    "PRO002",
                    List.of(
                            new CartItem(ProductType.HIGH_END_PHONE, 5),
                           new CartItem(ProductType.LAPTOP, 2)
                    )
            );

            // When & Then
            mockMvc.perform(post("/api/cart/calculate")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(asJsonString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.total", is(6800))); // 5*1000 + 2*900
        }

        @Test
        void calculateTotal_multipleQuantities_returnsCorrectTotal() throws Exception {
            // Given
            var request = new CartController.CartCalculationRequest(
                    "IND001",
                    List.of(
                            new CartItem(ProductType.HIGH_END_PHONE, 10),
                           new CartItem(ProductType.MID_RANGE_PHONE, 15),
                           new CartItem(ProductType.LAPTOP, 8)
                    )
            );

            // When & Then
            mockMvc.perform(post("/api/cart/calculate")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(asJsonString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.total", is(15000 + 12000 + 9600)));
        }



        @Test
        void calculateTotal_emptyCart_returnsZero() throws Exception {
            // Given
            var request = new CartController.CartCalculationRequest(
                    "IND001",
                    List.of()
            );

            // When & Then
            mockMvc.perform(post("/api/cart/calculate")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(asJsonString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.total", is(0)));
        }

        @Test
        void calculateTotal_invalidProductType_returnsBadRequest() throws Exception {
            // Given - Using invalid product type "INVALID_PRODUCT"
            String invalidRequestJson = """
                {
                    "clientId": "IND001",
                    "items": [
                        {
                            "productType": "INVALID_PRODUCT",
                            "quantity": 1
                        }
                    ]
                }
                """;

            // When & Then
            mockMvc.perform(post("/api/cart/calculate")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(invalidRequestJson))
                    .andExpect(status().isBadRequest());
        }

    }}