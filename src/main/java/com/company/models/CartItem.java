package com.company.models;

import java.util.Arrays;

public record CartItem(
        ProductType productType,
        int quantity
) {
    public CartItem {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if(productType == null) {
            throw new IllegalArgumentException("ProductType cannot be null");
        }
        if(Arrays.stream(ProductType.values()).noneMatch(pt -> pt == productType)) {
            throw new IllegalArgumentException("ProductType invalid");
        }
    }
}