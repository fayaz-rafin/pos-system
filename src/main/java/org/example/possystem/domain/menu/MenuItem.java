package org.example.possystem.domain.menu;

import org.example.possystem.util.Money;

public abstract class MenuItem {

    private final String id;
    private final String name;
    private final String category;
    private final Money price;


    public MenuItem(String id, String name, String category, Money price){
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
    public String getCategory() {
        return category;
    }
    public Money getPrice() {
        return price;
    }

}
