package com.company.controllers;

import com.company.dto.CartCalculationRequest;
import com.company.dto.CartTotalResponse;
import com.company.models.Client;
import com.company.models.ShoppingCart;
import com.company.repository.CartCalculationPort;
import com.company.services.impl.CartCalculationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartCalculationService cartCalculationService;
    private final CartCalculationPort cartCalculationPort;

    public CartController(CartCalculationService cartCalculationService, CartCalculationPort cartCalculationPort) {
        this.cartCalculationService = cartCalculationService;
        this.cartCalculationPort = cartCalculationPort;
    }

    @PostMapping("/calculate")
    @Operation(
            summary = "Client data in InMemoryClientRepository - IND001, PRO001, PRO002",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    example = """
                           {
                              "clientId": "IND001",
                              "items": [
                                {
                                  "productType": "HIGH_END_PHONE",
                                  "quantity": 1
                                },
                                {
                                  "productType": "MID_RANGE_PHONE",
                                  "quantity": 1
                                },
                                {
                                  "productType": "LAPTOP",
                                  "quantity": 1
                                }
                              ]
                           }
                """
                            )
                    )
            )
    )
    public ResponseEntity<CartTotalResponse> calculateTotal(@Valid @RequestBody CartCalculationRequest request) {
        Client client = cartCalculationPort.findClientById(request.clientId())
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));

        ShoppingCart cart = new ShoppingCart(client, request.items());
        BigDecimal total = cartCalculationService.calculateTotal(cart);

        return ResponseEntity.ok(new CartTotalResponse(total));

    }

}