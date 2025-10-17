package org.example.possystem.domain.menu;

import org.example.possystem.util.Money;

public class Food extends MenuItem {
    public Food(String id, String name, Category category, Money price) {
        super(id, name, category, price);
    }
}
