package com.company.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public record ShoppingCart(Client client, List<CartItem> items) {
    public ShoppingCart(Client client) {
        this(client, new ArrayList<>());
    }

    public ShoppingCart(Client client, List<CartItem> items) {
        this.client = client;
        this.items = new ArrayList<>(items);
    }

    public void addItem(CartItem item) {
        items.add(item);
    }

    @Override
    public List<CartItem> items() {
        return Collections.unmodifiableList(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}