package org.example.possystem.domain.menu;

import org.example.possystem.util.Money;

public abstract class MenuItem {

    private final String id;
    private final String name;
    private final Category category;
    private final Money price;


    public MenuItem(String id, String name, Category category, Money price){

        if (id == null) throw new IllegalArgumentException("ID cannot be null");
        if (name == null) throw new IllegalArgumentException("Name cannot be null");
        if (price == null) throw new IllegalArgumentException("Price cannot be null");
        if (category == null) throw new IllegalArgumentException("Category cannot be null");
        if (price.toCents() < 0) throw new IllegalArgumentException("Price cannot be negative");

        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;

    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public Category getCategory() {
        return category;
    }
    public Money getPrice() {
        return price;
    }

}
