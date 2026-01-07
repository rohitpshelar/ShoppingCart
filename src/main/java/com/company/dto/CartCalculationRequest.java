package com.company.dto;

import com.company.models.CartItem;

import java.util.List;

public record CartCalculationRequest(
        String clientId,
        List<CartItem> items
) {}
