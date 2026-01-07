package com.company.models;

public record CartItem(
        ProductType productType,
        int quantity
) {
    public CartItem {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }
}