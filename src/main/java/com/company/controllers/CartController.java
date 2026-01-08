package com.company.controllers;

import com.company.dto.CartCalculationRequest;
import com.company.dto.CartTotalResponse;
import com.company.models.Client;
import com.company.models.ShoppingCart;
import com.company.repository.CartCalculationPort;
import com.company.services.impl.CartCalculationService;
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
    public ResponseEntity<CartTotalResponse> calculateTotal(@Valid @RequestBody CartCalculationRequest request) {
        Client client = cartCalculationPort.findClientById(request.clientId())
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));

        ShoppingCart cart = new ShoppingCart(client, request.items());
        BigDecimal total = cartCalculationService.calculateTotal(cart);

        return ResponseEntity.ok(new CartTotalResponse(total));

    }

}